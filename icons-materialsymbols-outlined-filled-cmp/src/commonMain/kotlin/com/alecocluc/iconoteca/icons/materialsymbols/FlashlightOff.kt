package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlashlightOff: ImageVector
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
                moveTo(341f, 880f)
                lineTo(341f, 397f)
                lineTo(67f, 123f)
                lineTo(110f, 80f)
                lineTo(859f, 830f)
                lineTo(817f, 873f)
                lineTo(641f, 697f)
                lineTo(641f, 880f)
                lineTo(341f, 880f)
                close()
                moveTo(251f, 136f)
                lineTo(251f, 80f)
                lineTo(731f, 80f)
                lineTo(731f, 196f)
                lineTo(311f, 196f)
                lineTo(251f, 136f)
                close()
                moveTo(641f, 527f)
                lineTo(371f, 256f)
                lineTo(731f, 256f)
                lineTo(731f, 305f)
                lineTo(641f, 437f)
                lineTo(641f, 527f)
                close()
            }
        }.build()
        return _FlashlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff: ImageVector? = null
