package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderNotchOpen: ImageVector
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
            ) {
                moveTo(243.36f, 111.81f)
                arcTo(14f, 14f, 0f, false, false, 232f, 106f)
                horizontalLineTo(214f)
                verticalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(130.67f)
                arcToRelative(2f, 2f, 0f, false, true, -1.2f, -0.4f)
                lineTo(101.74f, 52.8f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, -8.4f, -2.8f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 64f)
                verticalLineTo(208f)
                horizontalLineToRelative(0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(211.1f)
                arcToRelative(6f, 6f, 0f, false, false, 5.69f, -4.1f)
                lineToRelative(28.49f, -85.47f)
                arcTo(14f, 14f, 0f, false, false, 243.36f, 111.81f)
                close()
                moveTo(40f, 62f)
                horizontalLineTo(93.34f)
                arcToRelative(2f, 2f, 0f, false, true, 1.2f, 0.4f)
                lineToRelative(27.73f, 20.8f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, 8.4f, 2.8f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                horizontalLineTo(146.43f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -7.77f, 2.35f)
                lineToRelative(-20f, 13.31f)
                arcToRelative(2f, 2f, 0f, false, true, -1.11f, 0.34f)
                horizontalLineTo(69.42f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, -13f, 8.8f)
                lineTo(38f, 176.84f)
                verticalLineTo(64f)
                arcTo(2f, 2f, 0f, false, true, 40f, 62f)
                close()
                moveToRelative(193.9f, 58.63f)
                lineTo(206.78f, 202f)
                horizontalLineTo(40.86f)
                lineToRelative(26.7f, -66.74f)
                arcTo(2f, 2f, 0f, false, true, 69.42f, 134f)
                horizontalLineToRelative(48.16f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 7.77f, -2.35f)
                lineToRelative(20f, -13.31f)
                arcToRelative(2f, 2f, 0f, false, true, 1.11f, -0.34f)
                horizontalLineTo(232f)
                arcToRelative(2f, 2f, 0f, false, true, 1.9f, 2.63f)
                close()
            }
        }.build()
        return _FolderNotchOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchOpen: ImageVector? = null
