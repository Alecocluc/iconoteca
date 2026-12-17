package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileCloud: ImageVector
    get() {
        if (_FileCloud != null) {
            return _FileCloud!!
        }
        _FileCloud = ImageVector.Builder(
            name = "FileCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 181f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 51f)
                horizontalLineTo(60.72f)
                curveTo(40.87f, 232f, 24f, 215.77f, 24f, 195.92f)
                arcToRelative(36f, 36f, 0f, false, true, 19.28f, -31.79f)
                arcToRelative(4f, 4f, 0f, false, true, 5.77f, 4.33f)
                arcToRelative(63.53f, 63.53f, 0f, false, false, -1f, 11.15f)
                arcTo(8.22f, 8.22f, 0f, false, false, 55.55f, 188f)
                arcTo(8f, 8f, 0f, false, false, 64f, 180f)
                arcToRelative(47.55f, 47.55f, 0f, false, true, 4.37f, -20f)
                horizontalLineToRelative(0f)
                arcTo(48f, 48f, 0f, false, true, 160f, 181f)
                close()
                moveToRelative(56f, -93f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
                moveToRelative(-27.31f, -8f)
                lineTo(160f, 51.31f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _FileCloud!!
    }

@Suppress("ObjectPropertyName")
private var _FileCloud: ImageVector? = null
