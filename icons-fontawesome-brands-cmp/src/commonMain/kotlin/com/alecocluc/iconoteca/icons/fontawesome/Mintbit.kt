package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Mintbit: ImageVector
    get() {
        if (_Mintbit != null) {
            return _Mintbit!!
        }
        _Mintbit = ImageVector.Builder(
            name = "Mintbit",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(73.2f, 512f)
                lineToRelative(0f, -73.1f)
                lineToRelative(292.5f, 0f)
                lineToRelative(0f, -73.2f)
                lineToRelative(73.2f, 0f)
                lineToRelative(0f, -146.3f)
                lineToRelative(73.1f, 0f)
                lineToRelative(0f, -219.4f)
                lineToRelative(-219.4f, 0f)
                lineToRelative(0f, 73.1f)
                lineToRelative(-146.3f, 0f)
                lineToRelative(0f, 73.2f)
                lineToRelative(-73.1f, 0f)
                lineToRelative(0f, 292.6f)
                lineToRelative(-73.2f, 0f)
                lineToRelative(0f, 73.1f)
                lineToRelative(73.2f, 0f)
                close()
                moveToRelative(73.1f, -219.4f)
                lineToRelative(73.2f, 0f)
                lineToRelative(0f, 73.1f)
                lineToRelative(-73.2f, 0f)
                lineToRelative(0f, -73.1f)
                close()
                moveToRelative(73.2f, -73.1f)
                lineToRelative(73.1f, 0f)
                lineToRelative(0f, 73.1f)
                lineToRelative(-73.2f, 0f)
                lineToRelative(0f, -73.2f)
                lineToRelative(0.1f, 0.1f)
                close()
                moveToRelative(73.1f, 0f)
                lineToRelative(0f, -73.2f)
                lineToRelative(73.2f, 0f)
                lineToRelative(0f, 73.1f)
                lineToRelative(-73.2f, 0f)
                lineToRelative(0f, 0.1f)
                close()
                moveTo(365.7f, 73.1f)
                lineToRelative(73.2f, 0f)
                lineToRelative(0f, 73.2f)
                lineToRelative(-73.2f, 0f)
                lineToRelative(0f, -73.2f)
                close()
            }
        }.build()
        return _Mintbit!!
    }

@Suppress("ObjectPropertyName")
private var _Mintbit: ImageVector? = null
