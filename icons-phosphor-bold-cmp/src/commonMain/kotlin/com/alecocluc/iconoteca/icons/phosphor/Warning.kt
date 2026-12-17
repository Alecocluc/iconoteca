package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.26f, 186.1f)
                lineTo(152.81f, 34.23f)
                horizontalLineToRelative(0f)
                arcToRelative(28.74f, 28.74f, 0f, false, false, -49.62f, 0f)
                lineTo(15.74f, 186.1f)
                arcToRelative(27.45f, 27.45f, 0f, false, false, 0f, 27.71f)
                arcTo(28.31f, 28.31f, 0f, false, false, 40.55f, 228f)
                horizontalLineToRelative(174.9f)
                arcToRelative(28.31f, 28.31f, 0f, false, false, 24.79f, -14.19f)
                arcTo(27.45f, 27.45f, 0f, false, false, 240.26f, 186.1f)
                close()
                moveToRelative(-20.8f, 15.7f)
                arcToRelative(4.46f, 4.46f, 0f, false, true, -4f, 2.2f)
                horizontalLineTo(40.55f)
                arcToRelative(4.46f, 4.46f, 0f, false, true, -4f, -2.2f)
                arcToRelative(3.56f, 3.56f, 0f, false, true, 0f, -3.73f)
                lineTo(124f, 46.2f)
                arcToRelative(4.77f, 4.77f, 0f, false, true, 8f, 0f)
                lineToRelative(87.44f, 151.87f)
                arcTo(3.56f, 3.56f, 0f, false, true, 219.46f, 201.8f)
                close()
                moveTo(116f, 136f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(28f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 176f)
                close()
            }
        }.build()
        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null
