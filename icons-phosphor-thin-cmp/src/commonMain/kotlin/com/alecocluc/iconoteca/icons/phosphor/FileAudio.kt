package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileAudio: ImageVector
    get() {
        if (_FileAudio != null) {
            return _FileAudio!!
        }
        _FileAudio = ImageVector.Builder(
            name = "FileAudio",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(97.53f, 132.3f)
                arcToRelative(4f, 4f, 0f, false, false, -4.36f, 0.87f)
                lineTo(70.34f, 156f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(70.34f)
                lineToRelative(22.83f, 22.83f)
                arcTo(4f, 4f, 0f, false, false, 100f, 224f)
                verticalLineTo(136f)
                arcTo(4f, 4f, 0f, false, false, 97.53f, 132.3f)
                close()
                moveToRelative(-5.53f, 82f)
                lineTo(74.83f, 197.17f)
                arcTo(4f, 4f, 0f, false, false, 72f, 196f)
                horizontalLineTo(52f)
                verticalLineTo(164f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineTo(92f, 145.66f)
                close()
                moveTo(148f, 180f)
                arcToRelative(36.52f, 36.52f, 0f, false, true, -18f, 31.45f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -6.9f)
                arcToRelative(28.5f, 28.5f, 0f, false, false, 0f, -49.1f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -6.9f)
                arcTo(36.52f, 36.52f, 0f, false, true, 148f, 180f)
                close()
                moveToRelative(62.83f, -94.83f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 41.65f)
                lineTo(198.34f, 84f)
                horizontalLineTo(156f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
