package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserCirclePlus: ImageVector
    get() {
        if (_UserCirclePlus != null) {
            return _UserCirclePlus!!
        }
        _UserCirclePlus = ImageVector.Builder(
            name = "UserCirclePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(18f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(50f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(206f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(62f)
                horizontalLineTo(176f)
                arcTo(6f, 6f, 0f, false, true, 170f, 56f)
                close()
                moveToRelative(58.59f, 55f)
                arcTo(101.9f, 101.9f, 0f, true, true, 145f, 27.41f)
                arcToRelative(6f, 6f, 0f, true, true, -2f, 11.83f)
                arcTo(91.66f, 91.66f, 0f, false, false, 128f, 38f)
                arcTo(89.95f, 89.95f, 0f, false, false, 62.49f, 189.64f)
                arcToRelative(77.53f, 77.53f, 0f, false, true, 40f, -31.38f)
                arcToRelative(46f, 46f, 0f, true, true, 51f, 0f)
                arcToRelative(77.53f, 77.53f, 0f, false, true, 40f, 31.38f)
                arcTo(89.65f, 89.65f, 0f, false, false, 218f, 128f)
                arcToRelative(91.76f, 91.76f, 0f, false, false, -1.24f, -15f)
                arcToRelative(6f, 6f, 0f, true, true, 11.83f, -2f)
                close()
                moveTo(128f, 154f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                arcTo(34f, 34f, 0f, false, false, 128f, 154f)
                close()
                moveToRelative(0f, 64f)
                arcTo(89.58f, 89.58f, 0f, false, false, 184.56f, 198f)
                arcToRelative(66f, 66f, 0f, false, false, -113.12f, 0f)
                arcTo(89.58f, 89.58f, 0f, false, false, 128f, 218f)
                close()
            }
        }.build()
        return _UserCirclePlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserCirclePlus: ImageVector? = null
