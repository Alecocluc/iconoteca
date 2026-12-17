package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Lifebuoy: ImageVector
    get() {
        if (_Lifebuoy != null) {
            return _Lifebuoy!!
        }
        _Lifebuoy = ImageVector.Builder(
            name = "Lifebuoy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(36.47f, 130f)
                arcToRelative(45.87f, 45.87f, 0f, false, false, 0f, -56f)
                lineToRelative(31.24f, -31.23f)
                arcToRelative(89.81f, 89.81f, 0f, false, true, 0f, 118.44f)
                close()
                moveTo(94f, 128f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, 34f)
                arcTo(34f, 34f, 0f, false, true, 94f, 128f)
                close()
                moveToRelative(93.22f, -67.71f)
                lineTo(156f, 91.53f)
                arcToRelative(45.87f, 45.87f, 0f, false, false, -56f, 0f)
                lineTo(68.78f, 60.29f)
                arcToRelative(89.81f, 89.81f, 0f, false, true, 118.44f, 0f)
                close()
                moveTo(60.29f, 68.78f)
                lineTo(91.53f, 100f)
                arcToRelative(45.87f, 45.87f, 0f, false, false, 0f, 56f)
                lineTo(60.29f, 187.22f)
                arcToRelative(89.81f, 89.81f, 0f, false, true, 0f, -118.44f)
                close()
                moveToRelative(8.49f, 126.93f)
                lineTo(100f, 164.47f)
                arcToRelative(45.87f, 45.87f, 0f, false, false, 56f, 0f)
                lineToRelative(31.23f, 31.24f)
                arcToRelative(89.81f, 89.81f, 0f, false, true, -118.44f, 0f)
                close()
            }
        }.build()
        return _Lifebuoy!!
    }

@Suppress("ObjectPropertyName")
private var _Lifebuoy: ImageVector? = null
