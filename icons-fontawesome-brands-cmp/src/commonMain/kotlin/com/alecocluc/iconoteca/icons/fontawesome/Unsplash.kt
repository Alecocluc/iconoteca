package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Unsplash: ImageVector
    get() {
        if (_Unsplash != null) {
            return _Unsplash!!
        }
        _Unsplash = ImageVector.Builder(
            name = "Unsplash",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 230.2f)
                lineToRelative(0f, 249.8f)
                lineToRelative(-448f, 0f)
                lineToRelative(0f, -249.8f)
                lineToRelative(141.1f, 0f)
                lineToRelative(0f, 124.9f)
                lineToRelative(165.7f, 0f)
                lineToRelative(0f, -124.9f)
                lineToRelative(141.1f, 0f)
                close()
                moveTo(306.9f, 32f)
                lineToRelative(-165.7f, 0f)
                lineToRelative(0f, 124.9f)
                lineToRelative(165.7f, 0f)
                lineToRelative(0f, -124.9f)
                close()
            }
        }.build()
        return _Unsplash!!
    }

@Suppress("ObjectPropertyName")
private var _Unsplash: ImageVector? = null
