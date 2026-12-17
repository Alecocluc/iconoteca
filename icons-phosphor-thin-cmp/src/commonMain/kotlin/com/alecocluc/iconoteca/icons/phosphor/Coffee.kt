package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Coffee: ImageVector
    get() {
        if (_Coffee != null) {
            return _Coffee!!
        }
        _Coffee = ImageVector.Builder(
            name = "Coffee",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 56f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(36f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 120f, 60f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 60f)
                close()
                moveToRelative(92f, 60f)
                verticalLineToRelative(8f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineToRelative(-0.41f)
                arcToRelative(92.53f, 92.53f, 0f, false, true, -35.76f, 48f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(68.17f)
                arcTo(92.34f, 92.34f, 0f, false, true, 28f, 136f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcTo(36f, 36f, 0f, false, true, 244f, 120f)
                close()
                moveToRelative(-40f, 16f)
                verticalLineTo(92f)
                horizontalLineTo(36f)
                verticalLineToRelative(44f)
                arcToRelative(84.28f, 84.28f, 0f, false, false, 48.21f, 76f)
                horizontalLineToRelative(71.58f)
                arcTo(84.28f, 84.28f, 0f, false, false, 204f, 136f)
                close()
                moveToRelative(32f, -16f)
                arcToRelative(28f, 28f, 0f, false, false, -24f, -27.71f)
                verticalLineTo(136f)
                arcToRelative(91.75f, 91.75f, 0f, false, true, -2.2f, 19.94f)
                arcTo(28f, 28f, 0f, false, false, 236f, 128f)
                close()
            }
        }.build()
        return _Coffee!!
    }

@Suppress("ObjectPropertyName")
private var _Coffee: ImageVector? = null
