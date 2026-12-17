package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Coffee: ImageVector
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
                moveTo(82f, 56f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(38f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 120f, 62f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 62f)
                close()
                moveToRelative(94f, 58f)
                verticalLineToRelative(8f)
                arcToRelative(38f, 38f, 0f, false, true, -36.94f, 38f)
                arcToRelative(94.55f, 94.55f, 0f, false, true, -31.13f, 44f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(62.07f)
                arcTo(94.34f, 94.34f, 0f, false, true, 26f, 136f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(208f)
                arcTo(38f, 38f, 0f, false, true, 246f, 120f)
                close()
                moveToRelative(-44f, 16f)
                verticalLineTo(94f)
                horizontalLineTo(38f)
                verticalLineToRelative(42f)
                arcToRelative(82.27f, 82.27f, 0f, false, false, 46.67f, 74f)
                horizontalLineToRelative(70.66f)
                arcTo(82.27f, 82.27f, 0f, false, false, 202f, 136f)
                close()
                moveToRelative(32f, -16f)
                arcToRelative(26f, 26f, 0f, false, false, -20f, -25.29f)
                verticalLineTo(136f)
                arcToRelative(93.18f, 93.18f, 0f, false, true, -1.69f, 17.64f)
                arcTo(26f, 26f, 0f, false, false, 234f, 128f)
                close()
            }
        }.build()
        return _Coffee!!
    }

@Suppress("ObjectPropertyName")
private var _Coffee: ImageVector? = null
