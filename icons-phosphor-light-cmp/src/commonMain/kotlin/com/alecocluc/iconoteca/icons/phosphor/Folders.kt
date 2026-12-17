package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Folders: ImageVector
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
                moveTo(224f, 66f)
                horizontalLineTo(154.67f)
                arcToRelative(2f, 2f, 0f, false, true, -1.2f, -0.4f)
                lineTo(125.73f, 44.8f)
                arcToRelative(14f, 14f, 0f, false, false, -8.4f, -2.8f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 56f)
                verticalLineTo(74f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 88f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(192.89f)
                arcTo(13.12f, 13.12f, 0f, false, false, 206f, 200.89f)
                verticalLineTo(182f)
                horizontalLineToRelative(18.89f)
                arcTo(13.12f, 13.12f, 0f, false, false, 238f, 168.89f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 224f, 66f)
                close()
                moveTo(194f, 200.89f)
                arcToRelative(1.11f, 1.11f, 0f, false, true, -1.11f, 1.11f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(85.33f)
                arcToRelative(2f, 2f, 0f, false, true, 1.2f, 0.4f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(14f, 14f, 0f, false, false, 8.4f, 2.8f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(1.11f, 1.11f, 0f, false, true, -1.11f, 1.11f)
                horizontalLineTo(206f)
                verticalLineTo(112f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(122.67f)
                arcToRelative(2f, 2f, 0f, false, true, -1.2f, -0.4f)
                lineTo(93.73f, 76.8f)
                arcToRelative(14f, 14f, 0f, false, false, -8.4f, -2.8f)
                horizontalLineTo(70f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(45.33f)
                arcToRelative(2f, 2f, 0f, false, true, 1.2f, 0.4f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(14f, 14f, 0f, false, false, 8.4f, 2.8f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Folders!!
    }

@Suppress("ObjectPropertyName")
private var _Folders: ImageVector? = null
