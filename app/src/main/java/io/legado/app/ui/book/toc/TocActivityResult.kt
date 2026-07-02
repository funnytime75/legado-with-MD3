package io.legado.app.ui.book.toc

import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

class TocActivityResult : ActivityResultContract<String, Triple<Int, Int, Boolean>?>() {

    companion object {
        const val EXTRA_BOOKMARK_TEXT = "bookmarkText"
        const val EXTRA_IS_BOOKMARK = "isBookmark"
    }

    override fun createIntent(context: Context, input: String): Intent {
        return Intent(context, TocActivity::class.java)
            .putExtra("bookUrl", input)
    }

    override fun parseResult(resultCode: Int, intent: Intent?): Triple<Int, Int, Boolean>? {
        if (resultCode == RESULT_OK) {
            intent?.let {
                return Triple(
                    it.getIntExtra("index", 0),
                    it.getIntExtra("chapterPos", 0),
                    it.getBooleanExtra("chapterChanged", false)
                )
            }
        }
        return null
    }
}

data class TocReadResult(
    val index: Int,
    val chapterPos: Int,
    val chapterChanged: Boolean,
    val bookmarkText: String?,
    val isBookmark: Boolean,
)

class TocReadActivityResult : ActivityResultContract<String, TocReadResult?>() {

    override fun createIntent(context: Context, input: String): Intent {
        return Intent(context, TocActivity::class.java)
            .putExtra("bookUrl", input)
    }

    override fun parseResult(resultCode: Int, intent: Intent?): TocReadResult? {
        if (resultCode != RESULT_OK || intent == null) {
            return null
        }
        return TocReadResult(
            index = intent.getIntExtra("index", 0),
            chapterPos = intent.getIntExtra("chapterPos", 0),
            chapterChanged = intent.getBooleanExtra("chapterChanged", false),
            bookmarkText = intent.getStringExtra(TocActivityResult.EXTRA_BOOKMARK_TEXT),
            isBookmark = intent.getBooleanExtra(TocActivityResult.EXTRA_IS_BOOKMARK, false),
        )
    }
}
