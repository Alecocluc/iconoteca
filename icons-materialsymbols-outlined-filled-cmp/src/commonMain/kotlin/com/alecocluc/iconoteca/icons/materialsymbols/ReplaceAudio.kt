package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ReplaceAudio: ImageVector
    get() {
        if (_ReplaceAudio != null) {
            return _ReplaceAudio!!
        }
        _ReplaceAudio = ImageVector.Builder(
            name = "ReplaceAudio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(131f, 340f)
                quadTo(163f, 222f, 260.5f, 151f)
                quadTo(358f, 80f, 480f, 80f)
                quadTo(571f, 80f, 650.5f, 122.5f)
                quadTo(730f, 165f, 780f, 241f)
                lineTo(780f, 110f)
                lineTo(840f, 110f)
                lineTo(840f, 340f)
                lineTo(610f, 340f)
                lineTo(610f, 280f)
                lineTo(734f, 280f)
                quadTo(692f, 214f, 625f, 177f)
                quadTo(558f, 140f, 480f, 140f)
                quadTo(383f, 140f, 304f, 194.5f)
                quadTo(225f, 249f, 193f, 340f)
                lineTo(131f, 340f)
                close()
                moveTo(328f, 842f)
                quadTo(290f, 804f, 290f, 750f)
                quadTo(290f, 696f, 328f, 658f)
                quadTo(366f, 620f, 420f, 620f)
                quadTo(440f, 620f, 457.5f, 625f)
                quadTo(475f, 630f, 490f, 640f)
                lineTo(490f, 420f)
                lineTo(670f, 420f)
                lineTo(670f, 480f)
                lineTo(550f, 480f)
                lineTo(550f, 750f)
                quadTo(550f, 804f, 512f, 842f)
                quadTo(474f, 880f, 420f, 880f)
                quadTo(366f, 880f, 328f, 842f)
                close()
            }
        }.build()
        return _ReplaceAudio!!
    }

@Suppress("ObjectPropertyName")
private var _ReplaceAudio: ImageVector? = null
