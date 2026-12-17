package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Wirsindhandwerk: ImageVector
    get() {
        if (_Wirsindhandwerk != null) {
            return _Wirsindhandwerk!!
        }
        _Wirsindhandwerk = ImageVector.Builder(
            name = "Wirsindhandwerk",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.9f, 479.8f)
                lineToRelative(83.4f, 0f)
                lineToRelative(0f, -112f)
                lineToRelative(-83.4f, 47f)
                lineToRelative(0f, 65f)
                close()
                moveToRelative(329f, 0f)
                lineToRelative(82.4f, 0f)
                lineToRelative(0f, -65f)
                lineToRelative(-82.4f, -47f)
                lineToRelative(0f, 112f)
                close()
                moveToRelative(0f, -448f)
                lineToRelative(0f, 219.8f)
                lineToRelative(-123.6f, -72.4f)
                lineToRelative(-121.7f, 72.4f)
                lineToRelative(0f, -219.8f)
                lineToRelative(-83.7f, 0f)
                lineToRelative(0f, 360.8f)
                lineToRelative(205.4f, -122.3f)
                lineToRelative(206f, 122.3f)
                lineToRelative(0f, -360.8f)
                lineToRelative(-82.3f, 0f)
                close()
            }
        }.build()
        return _Wirsindhandwerk!!
    }

@Suppress("ObjectPropertyName")
private var _Wirsindhandwerk: ImageVector? = null
