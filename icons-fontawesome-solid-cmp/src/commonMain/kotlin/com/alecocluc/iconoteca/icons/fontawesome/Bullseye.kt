package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bullseye: ImageVector
    get() {
        if (_Bullseye != null) {
            return _Bullseye!!
        }
        _Bullseye = ImageVector.Builder(
            name = "Bullseye",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 256f)
                arcToRelative(192f, 192f, 0f, true, false, -384f, 0f)
                arcToRelative(192f, 192f, 0f, true, false, 384f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(256f, 80f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(0f, -224f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, 288f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, -288f)
                close()
                moveTo(224f, 256f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _Bullseye!!
    }

@Suppress("ObjectPropertyName")
private var _Bullseye: ImageVector? = null
