package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ReplaceAudio: ImageVector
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
                moveTo(810f, 340f)
                lineTo(640f, 340f)
                quadTo(627f, 340f, 618.5f, 331.5f)
                quadTo(610f, 323f, 610f, 310f)
                quadTo(610f, 297f, 618.5f, 288.5f)
                quadTo(627f, 280f, 640f, 280f)
                lineTo(734f, 280f)
                quadTo(692f, 214f, 625f, 177f)
                quadTo(558f, 140f, 480f, 140f)
                quadTo(390f, 140f, 315.5f, 186.5f)
                quadTo(241f, 233f, 204f, 312f)
                quadTo(197f, 326f, 186f, 330f)
                quadTo(175f, 334f, 164f, 329f)
                quadTo(153f, 324f, 148f, 313.5f)
                quadTo(143f, 303f, 148f, 292f)
                quadTo(190f, 195f, 280.5f, 137.5f)
                quadTo(371f, 80f, 480f, 80f)
                quadTo(571f, 80f, 650.5f, 122.5f)
                quadTo(730f, 165f, 780f, 241f)
                lineTo(780f, 140f)
                quadTo(780f, 127f, 788.5f, 118.5f)
                quadTo(797f, 110f, 810f, 110f)
                quadTo(823f, 110f, 831.5f, 118.5f)
                quadTo(840f, 127f, 840f, 140f)
                lineTo(840f, 310f)
                quadTo(840f, 323f, 831.5f, 331.5f)
                quadTo(823f, 340f, 810f, 340f)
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
