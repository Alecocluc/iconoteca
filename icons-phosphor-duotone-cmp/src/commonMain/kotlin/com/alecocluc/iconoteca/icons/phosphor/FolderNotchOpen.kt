package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderNotchOpen: ImageVector
    get() {
        if (_FolderNotchOpen != null) {
            return _FolderNotchOpen!!
        }
        _FolderNotchOpen = ImageVector.Builder(
            name = "FolderNotchOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                verticalLineToRelative(24f)
                horizontalLineTo(146.42f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, -4.44f, 1.34f)
                lineToRelative(-20f, 13.32f)
                arcToRelative(8.07f, 8.07f, 0f, false, true, -4.44f, 1.34f)
                horizontalLineTo(69.42f)
                arcTo(8f, 8f, 0f, false, false, 62f, 133f)
                lineTo(32f, 208f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(93.33f)
                arcToRelative(8f, 8f, 0f, false, true, 4.8f, 1.6f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(8f, 8f, 0f, false, false, 4.8f, 1.6f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 110.64f)
                arcTo(16f, 16f, 0f, false, false, 232f, 104f)
                horizontalLineTo(216f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(130.67f)
                lineTo(102.94f, 51.2f)
                arcToRelative(16.14f, 16.14f, 0f, false, false, -9.6f, -3.2f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(208f)
                horizontalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(211.1f)
                arcToRelative(8f, 8f, 0f, false, false, 7.59f, -5.47f)
                lineToRelative(28.49f, -85.47f)
                arcTo(16.05f, 16.05f, 0f, false, false, 245f, 110.64f)
                close()
                moveTo(93.34f, 64f)
                lineToRelative(27.73f, 20.8f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 9.6f, 3.2f)
                horizontalLineTo(200f)
                verticalLineToRelative(16f)
                horizontalLineTo(146.43f)
                arcToRelative(16f, 16f, 0f, false, false, -8.88f, 2.69f)
                lineToRelative(-20f, 13.31f)
                horizontalLineTo(69.42f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -14.86f, 10.06f)
                lineTo(40f, 166.46f)
                verticalLineTo(64f)
                close()
                moveToRelative(112f, 136f)
                horizontalLineTo(43.82f)
                lineToRelative(25.6f, -64f)
                horizontalLineToRelative(48.16f)
                arcToRelative(16f, 16f, 0f, false, false, 8.88f, -2.69f)
                lineToRelative(20f, -13.31f)
                horizontalLineTo(232f)
                close()
            }
        }.build()
        return _FolderNotchOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchOpen: ImageVector? = null
