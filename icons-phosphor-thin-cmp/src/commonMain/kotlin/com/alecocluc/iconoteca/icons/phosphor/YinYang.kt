package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.YinYang: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveTo(36f, 128f)
                arcToRelative(92.1f, 92.1f, 0f, false, true, 92f, -92f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, 88f)
                arcToRelative(52f, 52f, 0f, false, false, -37.44f, 88f)
                arcTo(92.14f, 92.14f, 0f, false, true, 36f, 128f)
                close()
                moveToRelative(92f, 92f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, -88f)
                arcToRelative(52f, 52f, 0f, false, false, 37.44f, -88f)
                arcTo(92f, 92f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(8f, -44f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 176f)
                close()
                moveTo(120f, 80f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 120f, 80f)
                close()
            }
        }.build()
        return _YinYang!!
    }

@Suppress("ObjectPropertyName")
private var _YinYang: ImageVector? = null
