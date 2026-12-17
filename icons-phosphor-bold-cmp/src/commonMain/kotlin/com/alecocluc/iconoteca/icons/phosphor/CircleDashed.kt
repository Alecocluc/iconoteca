package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CircleDashed: ImageVector
    get() {
        if (_CircleDashed != null) {
            return _CircleDashed!!
        }
        _CircleDashed = ImageVector.Builder(
            name = "CircleDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92.38f, 38.05f)
                arcTo(12f, 12f, 0f, false, true, 101f, 23.42f)
                arcToRelative(108f, 108f, 0f, false, true, 54f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -6f, 23.23f)
                arcToRelative(84.11f, 84.11f, 0f, false, false, -42f, 0f)
                arcTo(12f, 12f, 0f, false, true, 92.38f, 38.05f)
                close()
                moveTo(50.94f, 52.34f)
                arcToRelative(108.1f, 108.1f, 0f, false, false, -27f, 46.76f)
                arcToRelative(12f, 12f, 0f, false, false, 8.37f, 14.77f)
                arcToRelative(12.2f, 12.2f, 0f, false, false, 3.2f, 0.43f)
                arcToRelative(12f, 12f, 0f, false, false, 11.56f, -8.8f)
                arcToRelative(84f, 84f, 0f, false, true, 21f, -36.35f)
                arcTo(12f, 12f, 0f, true, false, 50.94f, 52.34f)
                close()
                moveToRelative(-3.88f, 98.14f)
                arcToRelative(12f, 12f, 0f, false, false, -23.12f, 6.42f)
                arcToRelative(108f, 108f, 0f, false, false, 27f, 46.78f)
                arcTo(12f, 12f, 0f, false, false, 68f, 186.85f)
                arcTo(84f, 84f, 0f, false, true, 47.06f, 150.48f)
                close()
                moveTo(149f, 209.35f)
                arcToRelative(84f, 84f, 0f, false, true, -42f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, -6f, 23.23f)
                arcToRelative(108f, 108f, 0f, false, false, 54f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, -6f, -23.23f)
                close()
                moveToRelative(74.72f, -67.22f)
                arcTo(12f, 12f, 0f, false, false, 209f, 150.5f)
                arcToRelative(84f, 84f, 0f, false, true, -21f, 36.35f)
                arcToRelative(12f, 12f, 0f, false, false, 17.12f, 16.82f)
                arcToRelative(108.19f, 108.19f, 0f, false, false, 27f, -46.77f)
                arcTo(12f, 12f, 0f, false, false, 223.71f, 142.13f)
                close()
                moveToRelative(-14.77f, -36.61f)
                arcToRelative(12f, 12f, 0f, false, false, 23.12f, -6.42f)
                arcToRelative(108f, 108f, 0f, false, false, -27f, -46.78f)
                arcTo(12f, 12f, 0f, true, false, 188f, 69.15f)
                arcTo(84f, 84f, 0f, false, true, 208.94f, 105.52f)
                close()
            }
        }.build()
        return _CircleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _CircleDashed: ImageVector? = null
