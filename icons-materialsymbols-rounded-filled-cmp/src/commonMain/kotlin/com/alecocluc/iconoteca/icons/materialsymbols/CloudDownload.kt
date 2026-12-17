package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CloudDownload: ImageVector
    get() {
        if (_CloudDownload != null) {
            return _CloudDownload!!
        }
        _CloudDownload = ImageVector.Builder(
            name = "CloudDownload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 800f)
                quadTo(163f, 800f, 101.5f, 738.5f)
                quadTo(40f, 677f, 40f, 589f)
                quadTo(40f, 511f, 90f, 452f)
                quadTo(140f, 393f, 217f, 381f)
                quadTo(235f, 291f, 300f, 231f)
                quadTo(365f, 171f, 451f, 163f)
                lineTo(451f, 512f)
                lineTo(389f, 450f)
                quadTo(380f, 441f, 368f, 441f)
                quadTo(356f, 441f, 347f, 450f)
                quadTo(338f, 459f, 338f, 471.5f)
                quadTo(338f, 484f, 347f, 493f)
                lineTo(460f, 607f)
                quadTo(469f, 616f, 481f, 616f)
                quadTo(493f, 616f, 502f, 607f)
                lineTo(616f, 493f)
                quadTo(625f, 484f, 625f, 471.5f)
                quadTo(625f, 459f, 616f, 450f)
                quadTo(607f, 441f, 594.5f, 441f)
                quadTo(582f, 441f, 573f, 450f)
                lineTo(511f, 512f)
                lineTo(511f, 163f)
                quadTo(612f, 174f, 680f, 253f)
                quadTo(748f, 332f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(820f, 460f, 870f, 508.5f)
                quadTo(920f, 557f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(251f, 800f)
                close()
            }
        }.build()
        return _CloudDownload!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDownload: ImageVector? = null
