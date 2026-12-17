package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderDashed: ImageVector
    get() {
        if (_FolderDashed != null) {
            return _FolderDashed!!
        }
        _FolderDashed = ImageVector.Builder(
            name = "FolderDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(94f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(39.38f)
                arcTo(13.39f, 13.39f, 0f, false, true, 26f, 200.62f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(8.62f)
                arcTo(1.4f, 1.4f, 0f, false, false, 39.38f, 202f)
                horizontalLineTo(88f)
                arcTo(6f, 6f, 0f, false, true, 94f, 208f)
                close()
                moveToRelative(66f, -6f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(64f, -56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48.89f)
                arcToRelative(1.11f, 1.11f, 0f, false, true, -1.11f, 1.11f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(16.89f)
                arcTo(13.12f, 13.12f, 0f, false, false, 230f, 200.89f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 224f, 146f)
                close()
                moveToRelative(-8f, -72f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveTo(26f, 80f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(92.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, true, 9.9f, 4.1f)
                lineToRelative(29.65f, 29.66f)
                arcTo(6f, 6f, 0f, false, true, 128f, 86f)
                horizontalLineTo(32f)
                arcTo(6f, 6f, 0f, false, true, 26f, 80f)
                close()
                moveToRelative(12f, -6f)
                horizontalLineToRelative(75.51f)
                lineTo(94.1f, 54.59f)
                arcTo(2f, 2f, 0f, false, false, 92.69f, 54f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(-6f, 84f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, false, 32f, 158f)
                close()
            }
        }.build()
        return _FolderDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDashed: ImageVector? = null
