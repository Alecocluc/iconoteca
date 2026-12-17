package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Instalod: ImageVector
    get() {
        if (_Instalod != null) {
            return _Instalod!!
        }
        _Instalod = ImageVector.Builder(
            name = "Instalod",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(153.6f, 480f)
                lineToRelative(233.7f, 0f)
                lineToRelative(115.4f, -204.2f)
                lineToRelative(-298.3f, 57.4f)
                lineToRelative(-50.8f, 146.8f)
                close()
                moveTo(505f, 240.1f)
                lineTo(387.4f, 32f)
                lineTo(155.9f, 32f)
                lineTo(360.5f, 267.9f)
                lineTo(505f, 240.1f)
                close()
                moveTo(124.6f, 48.8f)
                lineTo(7.5f, 256f)
                lineTo(123.5f, 461.2f)
                lineTo(225.9f, 165.6f)
                lineTo(124.6f, 48.8f)
                close()
            }
        }.build()
        return _Instalod!!
    }

@Suppress("ObjectPropertyName")
private var _Instalod: ImageVector? = null
