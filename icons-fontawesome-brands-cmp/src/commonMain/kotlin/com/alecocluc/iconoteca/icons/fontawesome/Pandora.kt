package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Pandora: ImageVector
    get() {
        if (_Pandora != null) {
            return _Pandora!!
        }
        _Pandora = ImageVector.Builder(
            name = "Pandora",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.3f, 32f)
                lineTo(0f, 32f)
                lineTo(0f, 480f)
                lineTo(120.2f, 480f)
                curveToRelative(11.2f, 0f, 20.3f, -9.1f, 20.3f, -20.3f)
                lineToRelative(0f, -86.1f)
                lineToRelative(30.1f, 0f)
                curveToRelative(147.1f, 0f, 207.3f, -82.9f, 207.3f, -179.9f)
                curveToRelative(0f, -119.7f, -90.9f, -161.8f, -176.5f, -161.8f)
                close()
            }
        }.build()
        return _Pandora!!
    }

@Suppress("ObjectPropertyName")
private var _Pandora: ImageVector? = null
