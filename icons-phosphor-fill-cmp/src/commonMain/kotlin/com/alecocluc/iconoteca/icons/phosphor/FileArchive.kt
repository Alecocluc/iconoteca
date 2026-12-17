package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileArchive: ImageVector
    get() {
        if (_FileArchive != null) {
            return _FileArchive!!
        }
        _FileArchive = ImageVector.Builder(
            name = "FileArchive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(92f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(208f)
                horizontalLineTo(88.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 80f, 200.53f)
                arcTo(8f, 8f, 0f, false, true, 88f, 192f)
                horizontalLineToRelative(8f)
                verticalLineTo(176f)
                horizontalLineTo(88.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 80f, 168.53f)
                arcTo(8f, 8f, 0f, false, true, 88f, 160f)
                horizontalLineToRelative(8f)
                verticalLineTo(144f)
                horizontalLineTo(88.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 80f, 136.53f)
                arcTo(8f, 8f, 0f, false, true, 88f, 128f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-7.73f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(7.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(7.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(84f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(152f, 88f)
                verticalLineTo(44f)
                lineToRelative(44f, 44f)
                close()
            }
        }.build()
        return _FileArchive!!
    }

@Suppress("ObjectPropertyName")
private var _FileArchive: ImageVector? = null
