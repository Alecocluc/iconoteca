package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Genderless: ImageVector
    get() {
        if (_Genderless != null) {
            return _Genderless!!
        }
        _Genderless = ImageVector.Builder(
            name = "Genderless",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 128f)
                arcToRelative(128f, 128f, 0f, true, true, 0f, 256f)
                arcToRelative(128f, 128f, 0f, true, true, 0f, -256f)
                close()
                moveToRelative(0f, 320f)
                arcToRelative(192f, 192f, 0f, true, false, 0f, -384f)
                arcToRelative(192f, 192f, 0f, true, false, 0f, 384f)
                close()
            }
        }.build()
        return _Genderless!!
    }

@Suppress("ObjectPropertyName")
private var _Genderless: ImageVector? = null
