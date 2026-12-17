package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderSimpleStar: ImageVector
    get() {
        if (_FolderSimpleStar != null) {
            return _FolderSimpleStar!!
        }
        _FolderSimpleStar = ImageVector.Builder(
            name = "FolderSimpleStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(126f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 40f, 50f)
                horizontalLineTo(93.33f)
                arcToRelative(14.06f, 14.06f, 0f, false, true, 8.4f, 2.8f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.2f, 0.4f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(130.67f)
                arcToRelative(14f, 14f, 0f, false, true, -8.4f, -2.8f)
                lineTo(94.53f, 62.4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.2f, -0.4f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(80f)
                arcTo(6f, 6f, 0f, false, true, 126f, 208f)
                close()
                moveToRelative(109.82f, -41.76f)
                lineToRelative(-23.49f, 19.39f)
                lineToRelative(7.16f, 28.93f)
                arcToRelative(6f, 6f, 0f, false, true, -8.87f, 6.61f)
                lineTo(184f, 205.5f)
                lineToRelative(-26.62f, 15.67f)
                arcToRelative(6f, 6f, 0f, false, true, -8.87f, -6.61f)
                lineToRelative(7.16f, -28.93f)
                lineToRelative(-23.49f, -19.39f)
                arcToRelative(6f, 6f, 0f, false, true, 3.36f, -10.61f)
                lineToRelative(31f, -2.4f)
                lineToRelative(11.91f, -27.61f)
                arcToRelative(6f, 6f, 0f, false, true, 11f, 0f)
                lineToRelative(11.91f, 27.61f)
                lineToRelative(31f, 2.4f)
                arcToRelative(6f, 6f, 0f, false, true, 3.36f, 10.61f)
                close()
                moveToRelative(-19.1f, 0.21f)
                lineToRelative(-19.83f, -1.53f)
                arcToRelative(6f, 6f, 0f, false, true, -5f, -3.61f)
                lineTo(184f, 143.14f)
                lineToRelative(-7.84f, 18.17f)
                arcToRelative(6f, 6f, 0f, false, true, -5f, 3.61f)
                lineToRelative(-19.83f, 1.53f)
                lineToRelative(14.94f, 12.33f)
                arcToRelative(6f, 6f, 0f, false, true, 2f, 6.07f)
                lineToRelative(-4.63f, 18.74f)
                lineTo(181f, 193.36f)
                arcToRelative(6f, 6f, 0f, false, true, 6.08f, 0f)
                lineToRelative(17.37f, 10.23f)
                lineToRelative(-4.64f, -18.74f)
                arcToRelative(6f, 6f, 0f, false, true, 2f, -6.07f)
                close()
            }
        }.build()
        return _FolderSimpleStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleStar: ImageVector? = null
