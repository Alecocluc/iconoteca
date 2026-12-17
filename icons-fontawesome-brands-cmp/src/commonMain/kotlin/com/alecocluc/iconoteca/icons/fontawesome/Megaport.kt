package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Megaport: ImageVector
    get() {
        if (_Megaport != null) {
            return _Megaport!!
        }
        _Megaport = ImageVector.Builder(
            name = "Megaport",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.5f, 209.6f)
                lineToRelative(0f, 66.2f)
                lineToRelative(33.5f, 33.5f)
                lineToRelative(33.3f, -33.3f)
                lineToRelative(0f, -66.4f)
                lineToRelative(-33.4f, -33.4f)
                lineToRelative(-33.4f, 33.4f)
                close()
                moveTo(256f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveTo(401.1f, 422.4f)
                lineToRelative(-26.1f, 19.2f)
                lineToRelative(-26f, -19.2f)
                lineToRelative(0f, -65.5f)
                lineToRelative(-33.4f, -33.4f)
                lineToRelative(-33.4f, 33.4f)
                lineToRelative(0f, 65.5f)
                lineToRelative(-26.2f, 19.2f)
                lineToRelative(-26.1f, -19.2f)
                lineToRelative(0f, -65.5f)
                lineToRelative(-33.4f, -33.4f)
                lineToRelative(-33.5f, 33.4f)
                lineToRelative(0f, 65.5f)
                lineToRelative(-26.1f, 19.2f)
                lineToRelative(-26.1f, -19.2f)
                lineToRelative(0f, -87f)
                lineToRelative(59.5f, -59.5f)
                lineToRelative(0f, -87.9f)
                lineToRelative(59.5f, -59.5f)
                lineToRelative(0f, -75.6f)
                lineToRelative(26.1f, -19.2f)
                lineToRelative(26.1f, 19.2f)
                lineToRelative(0f, 75.6f)
                lineToRelative(59.5f, 59.5f)
                lineToRelative(0f, 87.6f)
                lineToRelative(59.7f, 59.7f)
                lineToRelative(0f, 87.1f)
                lineToRelative(-0.1f, 0f)
                close()
            }
        }.build()
        return _Megaport!!
    }

@Suppress("ObjectPropertyName")
private var _Megaport: ImageVector? = null
