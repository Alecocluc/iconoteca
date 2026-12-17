package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileAudio: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 160f)
                lineToRelative(24f, -24f)
                verticalLineToRelative(88f)
                lineTo(72f, 200f)
                horizontalLineTo(48f)
                verticalLineTo(160f)
                close()
                moveTo(152f, 32f)
                verticalLineTo(88f)
                horizontalLineToRelative(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(88f, 204.69f)
                lineTo(77.66f, 194.34f)
                arcTo(8f, 8f, 0f, false, false, 72f, 192f)
                horizontalLineTo(56f)
                verticalLineTo(168f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineTo(88f, 155.31f)
                close()
                moveTo(152f, 180f)
                arcToRelative(40.55f, 40.55f, 0f, false, true, -20f, 34.91f)
                arcTo(8f, 8f, 0f, false, true, 124f, 201.09f)
                arcToRelative(24.49f, 24.49f, 0f, false, false, 0f, -42.18f)
                arcTo(8f, 8f, 0f, false, true, 132f, 145.09f)
                arcTo(40.55f, 40.55f, 0f, false, true, 152f, 180f)
                close()
                moveToRelative(61.66f, -97.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineTo(216f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
