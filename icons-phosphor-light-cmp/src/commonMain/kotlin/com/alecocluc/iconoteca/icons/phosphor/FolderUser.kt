package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderUser: ImageVector
    get() {
        if (_FolderUser != null) {
            return _FolderUser!!
        }
        _FolderUser = ImageVector.Builder(
            name = "FolderUser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211.28f, 199f)
                arcToRelative(30f, 30f, 0f, true, false, -38.56f, 0f)
                arcToRelative(38.09f, 38.09f, 0f, false, false, -18.52f, 23.5f)
                arcToRelative(6f, 6f, 0f, false, false, 4.26f, 7.34f)
                arcToRelative(6.26f, 6.26f, 0f, false, false, 1.54f, 0.2f)
                arcToRelative(6f, 6f, 0f, false, false, 5.8f, -4.46f)
                curveTo(168.86f, 214f, 179.63f, 206f, 192f, 206f)
                reflectiveCurveToRelative(23.14f, 8f, 26.2f, 19.54f)
                arcToRelative(6f, 6f, 0f, false, false, 11.6f, -3.09f)
                arcTo(38.09f, 38.09f, 0f, false, false, 211.28f, 199f)
                close()
                moveTo(192f, 158f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 192f, 158f)
                close()
                moveToRelative(24f, -84f)
                horizontalLineTo(130.48f)
                lineTo(102.59f, 46.1f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200.61f)
                arcTo(13.4f, 13.4f, 0f, false, false, 39.38f, 214f)
                horizontalLineToRelative(81.18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(39.38f)
                arcTo(1.4f, 1.4f, 0f, false, true, 38f, 200.61f)
                verticalLineTo(86f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveTo(40f, 54f)
                horizontalLineTo(92.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineTo(113.51f, 74f)
                horizontalLineTo(38f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 40f, 54f)
                close()
            }
        }.build()
        return _FolderUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderUser: ImageVector? = null
