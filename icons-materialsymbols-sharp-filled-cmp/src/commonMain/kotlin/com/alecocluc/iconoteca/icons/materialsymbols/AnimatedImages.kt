package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AnimatedImages: ImageVector
    get() {
        if (_AnimatedImages != null) {
            return _AnimatedImages!!
        }
        _AnimatedImages = ImageVector.Builder(
            name = "AnimatedImages",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 521f)
                lineTo(702f, 380f)
                lineTo(490f, 239f)
                lineTo(490f, 521f)
                close()
                moveTo(154f, 886f)
                lineTo(74f, 269f)
                lineTo(198f, 255f)
                lineTo(198f, 762f)
                lineTo(806f, 762f)
                lineTo(815f, 807f)
                lineTo(154f, 886f)
                close()
                moveTo(258f, 702f)
                lineTo(258f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 702f)
                lineTo(258f, 702f)
                close()
            }
        }.build()
        return _AnimatedImages!!
    }

@Suppress("ObjectPropertyName")
private var _AnimatedImages: ImageVector? = null
