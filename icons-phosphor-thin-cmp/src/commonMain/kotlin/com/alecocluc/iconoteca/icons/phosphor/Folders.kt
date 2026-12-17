package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Folders: ImageVector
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
            ) {
                moveTo(224f, 68f)
                horizontalLineTo(154.67f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -0.8f)
                lineTo(124.53f, 46.4f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -7.2f, -2.4f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 56f)
                verticalLineTo(76f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 88f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(192.89f)
                arcTo(11.12f, 11.12f, 0f, false, false, 204f, 200.89f)
                verticalLineTo(180f)
                horizontalLineToRelative(20.89f)
                arcTo(11.12f, 11.12f, 0f, false, false, 236f, 168.89f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 224f, 68f)
                close()
                moveTo(196f, 200.89f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -3.11f, 3.11f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(85.33f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 7.2f, 2.4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -3.11f, 3.11f)
                horizontalLineTo(204f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(122.67f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -0.8f)
                lineTo(92.53f, 78.4f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -7.2f, -2.4f)
                horizontalLineTo(68f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(45.33f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 7.2f, 2.4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Folders!!
    }

@Suppress("ObjectPropertyName")
private var _Folders: ImageVector? = null
