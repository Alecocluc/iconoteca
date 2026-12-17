package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FolderSimpleUser: ImageVector
    get() {
        if (_FolderSimpleUser != null) {
            return _FolderSimpleUser!!
        }
        _FolderSimpleUser = ImageVector.Builder(
            name = "FolderSimpleUser",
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
                arcToRelative(6f, 6f, 0f, false, false, 11.6f, -3.08f)
                arcTo(38.09f, 38.09f, 0f, false, false, 211.28f, 199f)
                close()
                moveTo(192f, 158f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 192f, 158f)
                close()
                moveToRelative(38f, -70f)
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
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 40f, 50f)
                horizontalLineTo(93.33f)
                arcToRelative(14f, 14f, 0f, false, true, 8.4f, 2.8f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.2f, 0.4f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 88f)
                close()
            }
        }.build()
        return _FolderSimpleUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleUser: ImageVector? = null
