package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Firstdraft: ImageVector
    get() {
        if (_Firstdraft != null) {
            return _Firstdraft!!
        }
        _Firstdraft = ImageVector.Builder(
            name = "Firstdraft",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 192f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -25.6f)
                lineToRelative(166.4f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(89.6f, 0f)
                lineToRelative(0f, 25.6f)
                close()
                moveToRelative(-25.6f, 38.4f)
                lineToRelative(0f, 128f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-166.4f, 0f)
                lineToRelative(0f, 25.6f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -153.6f)
                lineToRelative(-25.6f, 0f)
                close()
                moveToRelative(25.6f, 192f)
                lineToRelative(-89.6f, 0f)
                lineToRelative(0f, 89.6f)
                lineToRelative(25.6f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -25.6f)
                close()
                moveTo(0f, 0f)
                lineToRelative(0f, 384f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(-384f, 0f)
                close()
            }
        }.build()
        return _Firstdraft!!
    }

@Suppress("ObjectPropertyName")
private var _Firstdraft: ImageVector? = null
