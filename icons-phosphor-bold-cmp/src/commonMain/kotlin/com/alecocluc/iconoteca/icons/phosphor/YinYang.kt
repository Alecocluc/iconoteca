package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.YinYang: ImageVector
    get() {
        if (_YinYang != null) {
            return _YinYang!!
        }
        _YinYang = ImageVector.Builder(
            name = "YinYang",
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
                moveTo(44f, 128f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, 84f, -84f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                arcToRelative(60f, 60f, 0f, false, false, -58.81f, 71.9f)
                arcTo(83.73f, 83.73f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(84f, 84f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                arcToRelative(60f, 60f, 0f, false, false, 58.81f, -71.9f)
                arcTo(83.94f, 83.94f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(16f, -36f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 176f)
                close()
                moveTo(112f, 80f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 80f)
                close()
            }
        }.build()
        return _YinYang!!
    }

@Suppress("ObjectPropertyName")
private var _YinYang: ImageVector? = null
