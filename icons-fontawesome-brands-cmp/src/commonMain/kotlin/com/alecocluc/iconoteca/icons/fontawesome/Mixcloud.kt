package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Mixcloud: ImageVector
    get() {
        if (_Mixcloud != null) {
            return _Mixcloud!!
        }
        _Mixcloud = ImageVector.Builder(
            name = "Mixcloud",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213f, 346.6f)
                lineToRelative(-33.2f, 0f)
                lineToRelative(0f, -151.5f)
                lineToRelative(6.2f, -21.6f)
                lineToRelative(-10.7f, 0f)
                lineToRelative(-38.1f, 173.1f)
                lineToRelative(-61f, 0f)
                lineToRelative(-38.4f, -173.1f)
                lineToRelative(-10.5f, 0f)
                lineToRelative(5.9f, 21.6f)
                lineToRelative(0f, 151.5f)
                lineToRelative(-33.2f, 0f)
                lineToRelative(0f, -181.6f)
                lineToRelative(65.7f, 0f)
                lineToRelative(36.6f, 173.1f)
                lineToRelative(8.5f, 0f)
                lineToRelative(36.6f, -173.1f)
                lineToRelative(65.7f, 0f)
                lineToRelative(0f, 181.6f)
                close()
                moveToRelative(331.5f, -63f)
                lineToRelative(-86f, 62.1f)
                lineToRelative(0f, -38.1f)
                lineToRelative(72.9f, -51.8f)
                lineToRelative(-72.9f, -51.8f)
                lineToRelative(0f, -38.1f)
                lineToRelative(86f, 62.3f)
                lineToRelative(9.3f, 0f)
                lineToRelative(86.3f, -62.3f)
                lineToRelative(0f, 38.1f)
                lineToRelative(-73.1f, 51.8f)
                lineToRelative(73.1f, 51.8f)
                lineToRelative(0f, 38.1f)
                lineToRelative(-86.3f, -62.1f)
                lineToRelative(-9.3f, 0f)
                close()
                moveTo(430.2f, 272.3f)
                lineToRelative(-182f, 0f)
                lineToRelative(0f, -33.1f)
                lineToRelative(182f, 0f)
                lineToRelative(0f, 33.1f)
                close()
            }
        }.build()
        return _Mixcloud!!
    }

@Suppress("ObjectPropertyName")
private var _Mixcloud: ImageVector? = null
