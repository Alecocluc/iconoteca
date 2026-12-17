package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileAudio: ImageVector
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
                moveTo(98.3f, 130.46f)
                arcToRelative(6f, 6f, 0f, false, false, -6.54f, 1.3f)
                lineTo(69.51f, 154f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(69.51f)
                lineToRelative(22.25f, 22.24f)
                arcTo(6f, 6f, 0f, false, false, 102f, 224f)
                verticalLineTo(136f)
                arcTo(6f, 6f, 0f, false, false, 98.3f, 130.46f)
                close()
                moveToRelative(-8.3f, 79f)
                lineTo(76.24f, 195.76f)
                arcTo(6f, 6f, 0f, false, false, 72f, 194f)
                horizontalLineTo(54f)
                verticalLineTo(166f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -1.76f)
                lineTo(90f, 150.49f)
                close()
                moveTo(150f, 180f)
                arcToRelative(38.53f, 38.53f, 0f, false, true, -19f, 33.18f)
                arcTo(6f, 6f, 0f, false, true, 125f, 202.82f)
                arcToRelative(26.5f, 26.5f, 0f, false, false, 0f, -45.64f)
                arcTo(6f, 6f, 0f, false, true, 131f, 146.82f)
                arcTo(38.53f, 38.53f, 0f, false, true, 150f, 180f)
                close()
                moveToRelative(62.24f, -96.24f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
