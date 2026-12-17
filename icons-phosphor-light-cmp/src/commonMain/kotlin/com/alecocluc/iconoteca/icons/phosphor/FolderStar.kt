package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderStar: ImageVector
    get() {
        if (_FolderStar != null) {
            return _FolderStar!!
        }
        _FolderStar = ImageVector.Builder(
            name = "FolderStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 86f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(130.48f)
                lineToRelative(-27.9f, -27.9f)
                arcTo(13.9f, 13.9f, 0f, false, false, 92.69f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200.61f)
                arcTo(13.39f, 13.39f, 0f, false, false, 39.38f, 214f)
                horizontalLineToRelative(81.18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(39.38f)
                arcTo(1.4f, 1.4f, 0f, false, true, 38f, 200.61f)
                verticalLineTo(86f)
                close()
                moveTo(40f, 54f)
                horizontalLineTo(92.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.58f)
                lineTo(113.52f, 74f)
                horizontalLineTo(38f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
                moveTo(237.72f, 159.8f)
                arcToRelative(6f, 6f, 0f, false, false, -5.26f, -4.17f)
                lineToRelative(-31f, -2.4f)
                lineToRelative(-11.91f, -27.61f)
                arcToRelative(6f, 6f, 0f, false, false, -11f, 0f)
                lineToRelative(-11.91f, 27.61f)
                lineToRelative(-31f, 2.4f)
                arcToRelative(6f, 6f, 0f, false, false, -3.36f, 10.61f)
                lineToRelative(23.49f, 19.39f)
                lineToRelative(-7.16f, 28.93f)
                arcToRelative(6f, 6f, 0f, false, false, 8.87f, 6.61f)
                lineTo(184f, 205.5f)
                lineToRelative(26.62f, 15.67f)
                arcToRelative(6f, 6f, 0f, false, false, 8.87f, -6.61f)
                lineToRelative(-7.16f, -28.93f)
                lineToRelative(23.49f, -19.39f)
                arcTo(6f, 6f, 0f, false, false, 237.72f, 159.8f)
                close()
                moveToRelative(-35.94f, 19f)
                arcToRelative(6f, 6f, 0f, false, false, -2f, 6.07f)
                lineToRelative(4.64f, 18.74f)
                lineTo(187f, 193.36f)
                arcToRelative(6f, 6f, 0f, false, false, -6.08f, 0f)
                lineToRelative(-17.37f, 10.23f)
                lineToRelative(4.63f, -18.74f)
                arcToRelative(6f, 6f, 0f, false, false, -2f, -6.07f)
                lineToRelative(-14.94f, -12.33f)
                lineToRelative(19.83f, -1.53f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, -3.61f)
                lineTo(184f, 143.14f)
                lineToRelative(7.84f, 18.17f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, 3.61f)
                lineToRelative(19.83f, 1.53f)
                close()
            }
        }.build()
        return _FolderStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderStar: ImageVector? = null
