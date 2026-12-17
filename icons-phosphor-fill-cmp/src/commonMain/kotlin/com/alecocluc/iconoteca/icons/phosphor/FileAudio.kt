package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileAudio: ImageVector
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
                moveTo(152f, 180f)
                arcToRelative(40.55f, 40.55f, 0f, false, true, -20f, 34.91f)
                arcTo(8f, 8f, 0f, false, true, 124f, 201.09f)
                arcToRelative(24.49f, 24.49f, 0f, false, false, 0f, -42.18f)
                arcTo(8f, 8f, 0f, false, true, 132f, 145.09f)
                arcTo(40.55f, 40.55f, 0f, false, true, 152f, 180f)
                close()
                moveTo(99.06f, 128.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(68.69f, 152f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(68.69f)
                lineToRelative(21.65f, 21.66f)
                arcTo(8f, 8f, 0f, false, false, 104f, 224f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, false, 99.06f, 128.61f)
                close()
                moveTo(216f, 88f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
                moveToRelative(-56f, -8f)
                horizontalLineToRelative(28.69f)
                lineTo(160f, 51.31f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
