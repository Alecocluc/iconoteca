package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Compass: ImageVector
    get() {
        if (_Compass != null) {
            return _Compass!!
        }
        _Compass = ImageVector.Builder(
            name = "Compass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(163.27f, 77f)
                lineToRelative(-56f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, -6.3f, 6.3f)
                lineToRelative(-24f, 56f)
                arcTo(12f, 12f, 0f, false, false, 92.73f, 179f)
                lineToRelative(56f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 6.3f, -6.3f)
                lineToRelative(24f, -56f)
                arcTo(12f, 12f, 0f, false, false, 163.27f, 77f)
                close()
                moveToRelative(-28.41f, 57.89f)
                lineToRelative(-24f, 10.29f)
                lineToRelative(10.29f, -24f)
                lineToRelative(24f, -10.29f)
                close()
            }
        }.build()
        return _Compass!!
    }

@Suppress("ObjectPropertyName")
private var _Compass: ImageVector? = null
