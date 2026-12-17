package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Baby: ImageVector
    get() {
        if (_Baby != null) {
            return _Baby!!
        }
        _Baby = ImageVector.Builder(
            name = "Baby",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 144f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 92f, 144f)
                close()
                moveToRelative(72f, -32f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 164f, 112f)
                close()
                moveToRelative(-14.4f, 49.85f)
                arcToRelative(41f, 41f, 0f, false, true, -43.2f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, -12.8f, 20.3f)
                arcToRelative(65f, 65f, 0f, false, false, 68.8f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, -12.8f, -20.3f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84.1f, 84.1f, 0f, false, false, -78.08f, -83.77f)
                curveToRelative(-9.31f, 14.09f, -9.89f, 27f, -9.92f, 27.83f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, -0.06f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                curveToRelative(0f, -0.65f, 0.1f, -11.19f, 5.52f, -24.92f)
                arcTo(84f, 84f, 0f, true, false, 212f, 128f)
                close()
            }
        }.build()
        return _Baby!!
    }

@Suppress("ObjectPropertyName")
private var _Baby: ImageVector? = null
