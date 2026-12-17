package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LinearScale: ImageVector
    get() {
        if (_LinearScale != null) {
            return _LinearScale!!
        }
        _LinearScale = ImageVector.Builder(
            name = "LinearScale",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 680f)
                quadTo(606f, 680f, 551f, 633f)
                quadTo(496f, 586f, 482f, 510f)
                lineTo(276f, 510f)
                quadTo(266f, 539f, 239.5f, 559.5f)
                quadTo(213f, 580f, 179f, 580f)
                quadTo(138f, 580f, 108.5f, 550.5f)
                quadTo(79f, 521f, 79f, 480f)
                quadTo(79f, 439f, 108.5f, 409.5f)
                quadTo(138f, 380f, 179f, 380f)
                quadTo(213f, 380f, 239.5f, 400.5f)
                quadTo(266f, 421f, 276f, 450f)
                lineTo(482f, 450f)
                quadTo(496f, 374f, 551f, 327f)
                quadTo(606f, 280f, 680f, 280f)
                quadTo(763f, 280f, 821.5f, 338.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 821.5f, 621.5f)
                quadTo(763f, 680f, 680f, 680f)
                close()
                moveTo(779.5f, 579.5f)
                quadTo(820f, 539f, 820f, 480f)
                quadTo(820f, 421f, 779.5f, 380.5f)
                quadTo(739f, 340f, 680f, 340f)
                quadTo(621f, 340f, 580.5f, 380.5f)
                quadTo(540f, 421f, 540f, 480f)
                quadTo(540f, 539f, 580.5f, 579.5f)
                quadTo(621f, 620f, 680f, 620f)
                quadTo(739f, 620f, 779.5f, 579.5f)
                close()
            }
        }.build()
        return _LinearScale!!
    }

@Suppress("ObjectPropertyName")
private var _LinearScale: ImageVector? = null
