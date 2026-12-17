package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileAudio: ImageVector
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
                moveTo(96.59f, 124.91f)
                arcToRelative(12f, 12f, 0f, false, false, -13.08f, 2.6f)
                lineTo(63f, 148f)
                horizontalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(63f)
                lineToRelative(20.48f, 20.48f)
                arcTo(12f, 12f, 0f, false, false, 104f, 224f)
                verticalLineTo(136f)
                arcTo(12f, 12f, 0f, false, false, 96.59f, 124.91f)
                close()
                moveTo(80f, 195f)
                lineToRelative(-3.51f, -3.52f)
                arcTo(12f, 12f, 0f, false, false, 68f, 188f)
                horizontalLineTo(56f)
                verticalLineTo(172f)
                horizontalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.51f)
                lineTo(80f, 165f)
                close()
                moveToRelative(80f, -15f)
                arcToRelative(44.55f, 44.55f, 0f, false, true, -21.95f, 38.36f)
                arcTo(12f, 12f, 0f, true, true, 126f, 197.64f)
                arcToRelative(20.51f, 20.51f, 0f, false, false, 0f, -35.28f)
                arcToRelative(12f, 12f, 0f, true, true, 12.1f, -20.72f)
                arcTo(44.55f, 44.55f, 0f, false, true, 160f, 180f)
                close()
                moveTo(216.49f, 79.51f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                horizontalLineTo(172f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.51f)
                close()
                moveTo(160f, 57f)
                lineToRelative(23f, 23f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
