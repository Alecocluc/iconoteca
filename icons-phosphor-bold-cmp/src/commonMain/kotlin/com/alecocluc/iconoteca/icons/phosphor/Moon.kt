package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.37f, 139.4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -3f)
                arcTo(84.07f, 84.07f, 0f, false, true, 119.6f, 31.59f)
                arcToRelative(12f, 12f, 0f, false, false, -15f, -15f)
                arcTo(108.86f, 108.86f, 0f, false, false, 49.69f, 55.07f)
                arcTo(108f, 108f, 0f, false, false, 136f, 228f)
                arcToRelative(107.09f, 107.09f, 0f, false, false, 64.93f, -21.69f)
                arcToRelative(108.86f, 108.86f, 0f, false, false, 38.44f, -54.94f)
                arcTo(12f, 12f, 0f, false, false, 236.37f, 139.4f)
                close()
                moveToRelative(-49.88f, 47.74f)
                arcTo(84f, 84f, 0f, false, true, 68.86f, 69.51f)
                arcTo(84.93f, 84.93f, 0f, false, true, 92.27f, 48.29f)
                quadTo(92f, 52.13f, 92f, 56f)
                arcTo(108.12f, 108.12f, 0f, false, false, 200f, 164f)
                quadToRelative(3.87f, 0f, 7.71f, -0.27f)
                arcTo(84.79f, 84.79f, 0f, false, true, 186.49f, 187.14f)
                close()
            }
        }.build()
        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
