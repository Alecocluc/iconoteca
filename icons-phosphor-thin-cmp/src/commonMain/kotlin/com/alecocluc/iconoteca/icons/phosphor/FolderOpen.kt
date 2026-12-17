package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderOpen: ImageVector
    get() {
        if (_FolderOpen != null) {
            return _FolderOpen!!
        }
        _FolderOpen = ImageVector.Builder(
            name = "FolderOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.72f, 113f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, -9.73f, -5f)
                horizontalLineTo(212f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(130.66f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -0.8f)
                lineTo(100.53f, 54.4f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -7.2f, -2.4f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(208f)
                horizontalLineToRelative(0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(211.09f)
                arcToRelative(4f, 4f, 0f, false, false, 3.79f, -2.74f)
                lineToRelative(28.49f, -85.47f)
                arcTo(11.86f, 11.86f, 0f, false, false, 241.72f, 113f)
                close()
                moveTo(40f, 60f)
                horizontalLineTo(93.33f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                lineToRelative(27.73f, 20.8f)
                arcToRelative(12.07f, 12.07f, 0f, false, false, 7.2f, 2.4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(69.76f)
                arcToRelative(12f, 12f, 0f, false, false, -11.38f, 8.21f)
                lineTo(36f, 183.35f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 40f, 60f)
                close()
                moveToRelative(195.78f, 61.26f)
                lineTo(208.2f, 204f)
                horizontalLineTo(37.55f)
                lineTo(66f, 118.74f)
                arcTo(4f, 4f, 0f, false, true, 69.76f, 116f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, 3.79f, 5.26f)
                close()
            }
        }.build()
        return _FolderOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen: ImageVector? = null
