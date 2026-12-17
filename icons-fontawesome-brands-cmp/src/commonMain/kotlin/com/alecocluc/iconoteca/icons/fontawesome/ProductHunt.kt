package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.ProductHunt: ImageVector
    get() {
        if (_ProductHunt != null) {
            return _ProductHunt!!
        }
        _ProductHunt = ImageVector.Builder(
            name = "ProductHunt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(326.3f, 218.8f)
                curveToRelative(0f, 20.5f, -16.7f, 37.2f, -37.2f, 37.2f)
                lineToRelative(-70.3f, 0f)
                lineToRelative(0f, -74.4f)
                lineToRelative(70.3f, 0f)
                curveToRelative(20.5f, 0f, 37.2f, 16.7f, 37.2f, 37.2f)
                close()
                moveTo(8f, 256f)
                arcToRelative(248f, 248f, 0f, true, true, 496f, 0f)
                arcToRelative(248f, 248f, 0f, true, true, -496f, 0f)
                close()
                moveToRelative(367.9f, -37.2f)
                curveToRelative(0f, -47.9f, -38.9f, -86.8f, -86.8f, -86.8f)
                lineToRelative(-119.9f, 0f)
                lineToRelative(0f, 248f)
                lineToRelative(49.6f, 0f)
                lineToRelative(0f, -74.4f)
                lineToRelative(70.3f, 0f)
                curveToRelative(47.9f, 0f, 86.8f, -38.9f, 86.8f, -86.8f)
                close()
            }
        }.build()
        return _ProductHunt!!
    }

@Suppress("ObjectPropertyName")
private var _ProductHunt: ImageVector? = null
