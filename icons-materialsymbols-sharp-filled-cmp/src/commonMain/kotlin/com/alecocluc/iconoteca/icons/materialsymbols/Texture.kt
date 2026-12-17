package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Texture: ImageVector
    get() {
        if (_Texture != null) {
            return _Texture!!
        }
        _Texture = ImageVector.Builder(
            name = "Texture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124f, 839f)
                lineTo(124f, 794.24f)
                lineTo(795f, 122f)
                lineTo(837f, 122f)
                lineTo(837f, 165.76f)
                lineTo(165f, 839f)
                lineTo(124f, 839f)
                close()
                moveTo(120f, 562f)
                lineTo(120f, 476f)
                lineTo(476f, 120f)
                lineTo(562f, 120f)
                lineTo(120f, 562f)
                close()
                moveTo(120f, 242f)
                lineTo(120f, 120f)
                lineTo(242f, 120f)
                lineTo(120f, 242f)
                close()
                moveTo(718f, 840f)
                lineTo(840f, 718f)
                lineTo(840f, 840f)
                lineTo(718f, 840f)
                close()
                moveTo(398f, 840f)
                lineTo(840f, 398f)
                lineTo(840f, 484f)
                lineTo(484f, 840f)
                lineTo(398f, 840f)
                close()
            }
        }.build()
        return _Texture!!
    }

@Suppress("ObjectPropertyName")
private var _Texture: ImageVector? = null
