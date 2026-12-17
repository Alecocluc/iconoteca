package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DownloadDone: ImageVector
    get() {
        if (_DownloadDone != null) {
            return _DownloadDone!!
        }
        _DownloadDone = ImageVector.Builder(
            name = "DownloadDone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 538f)
                lineTo(737f, 181f)
                quadTo(746f, 172f, 758f, 172.5f)
                quadTo(770f, 173f, 779f, 182f)
                quadTo(788f, 191f, 788f, 203f)
                quadTo(788f, 215f, 779f, 224f)
                lineTo(401f, 602f)
                quadTo(392f, 611f, 380f, 611f)
                quadTo(368f, 611f, 359f, 602f)
                lineTo(181f, 424f)
                quadTo(172f, 415f, 172.5f, 403f)
                quadTo(173f, 391f, 182f, 382f)
                quadTo(191f, 373f, 203f, 373f)
                quadTo(215f, 373f, 224f, 382f)
                lineTo(380f, 538f)
                close()
                moveTo(230f, 800f)
                quadTo(217f, 800f, 208.5f, 791.5f)
                quadTo(200f, 783f, 200f, 770f)
                quadTo(200f, 757f, 208.5f, 748.5f)
                quadTo(217f, 740f, 230f, 740f)
                lineTo(730f, 740f)
                quadTo(743f, 740f, 751.5f, 748.5f)
                quadTo(760f, 757f, 760f, 770f)
                quadTo(760f, 783f, 751.5f, 791.5f)
                quadTo(743f, 800f, 730f, 800f)
                lineTo(230f, 800f)
                close()
            }
        }.build()
        return _DownloadDone!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadDone: ImageVector? = null
