package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Folders: ImageVector
    get() {
        if (_Folders != null) {
            return _Folders!!
        }
        _Folders = ImageVector.Builder(
            name = "Folders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 80f)
                verticalLineToRelative(88.89f)
                arcToRelative(7.11f, 7.11f, 0f, false, true, -7.11f, 7.11f)
                horizontalLineTo(200f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(122.67f)
                arcToRelative(8f, 8f, 0f, false, true, -4.8f, -1.6f)
                lineTo(90.13f, 81.6f)
                arcToRelative(8f, 8f, 0f, false, false, -4.8f, -1.6f)
                horizontalLineTo(64f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(45.33f)
                arcToRelative(8f, 8f, 0f, false, true, 4.8f, 1.6f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(8f, 8f, 0f, false, false, 4.8f, 1.6f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                horizontalLineTo(154.67f)
                lineTo(126.93f, 43.2f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, -9.6f, -3.2f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 56f)
                verticalLineTo(72f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 88f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(192.89f)
                arcTo(15.13f, 15.13f, 0f, false, false, 208f, 200.89f)
                verticalLineTo(184f)
                horizontalLineToRelative(16.89f)
                arcTo(15.13f, 15.13f, 0f, false, false, 240f, 168.89f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 224f, 64f)
                close()
                moveTo(192f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(85.33f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 9.6f, 3.2f)
                horizontalLineTo(192f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(208f)
                verticalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(122.67f)
                lineTo(94.93f, 75.2f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, -9.6f, -3.2f)
                horizontalLineTo(72f)
                verticalLineTo(56f)
                horizontalLineToRelative(45.33f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(16.12f, 16.12f, 0f, false, false, 9.6f, 3.2f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _Folders!!
    }

@Suppress("ObjectPropertyName")
private var _Folders: ImageVector? = null
