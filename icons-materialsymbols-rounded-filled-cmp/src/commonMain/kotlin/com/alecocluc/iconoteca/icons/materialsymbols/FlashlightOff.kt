package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlashlightOff: ImageVector
    get() {
        if (_FlashlightOff != null) {
            return _FlashlightOff!!
        }
        _FlashlightOff = ImageVector.Builder(
            name = "FlashlightOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(341f, 820f)
                lineTo(341f, 397f)
                lineTo(88f, 144f)
                quadTo(79f, 135f, 79f, 123f)
                quadTo(79f, 111f, 88f, 102f)
                quadTo(97f, 93f, 109.5f, 93f)
                quadTo(122f, 93f, 131f, 102f)
                lineTo(838f, 809f)
                quadTo(847f, 818f, 847f, 830f)
                quadTo(847f, 842f, 838f, 851f)
                quadTo(829f, 860f, 816.5f, 860f)
                quadTo(804f, 860f, 795f, 851f)
                lineTo(641f, 697f)
                lineTo(641f, 820f)
                quadTo(641f, 845f, 623.5f, 862.5f)
                quadTo(606f, 880f, 581f, 880f)
                lineTo(401f, 880f)
                quadTo(376f, 880f, 358.5f, 862.5f)
                quadTo(341f, 845f, 341f, 820f)
                close()
                moveTo(311f, 196f)
                lineTo(251f, 136f)
                quadTo(251f, 111f, 268.5f, 95.5f)
                quadTo(286f, 80f, 311f, 80f)
                lineTo(671f, 80f)
                quadTo(696f, 80f, 713.5f, 97.5f)
                quadTo(731f, 115f, 731f, 140f)
                lineTo(731f, 196f)
                lineTo(311f, 196f)
                close()
                moveTo(641f, 527f)
                lineTo(371f, 256f)
                lineTo(731f, 256f)
                lineTo(731f, 286f)
                quadTo(731f, 295f, 728.5f, 303.5f)
                quadTo(726f, 312f, 721f, 320f)
                lineTo(641f, 437f)
                lineTo(641f, 527f)
                close()
            }
        }.build()
        return _FlashlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff: ImageVector? = null
