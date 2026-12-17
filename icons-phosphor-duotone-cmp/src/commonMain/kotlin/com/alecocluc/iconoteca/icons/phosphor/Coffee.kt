package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Coffee: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(88f, 88f, 0f, false, true, -51.3f, 80f)
                horizontalLineTo(83.3f)
                arcTo(88f, 88f, 0f, false, true, 32f, 136f)
                verticalLineTo(88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 56f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(40f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 120f, 64f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 64f)
                close()
                moveToRelative(96f, 56f)
                verticalLineToRelative(8f)
                arcToRelative(40f, 40f, 0f, false, true, -37.51f, 39.91f)
                arcToRelative(96.59f, 96.59f, 0f, false, true, -27f, 40.09f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56.54f)
                arcTo(96.3f, 96.3f, 0f, false, true, 24f, 136f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(40f, 40f, 0f, false, true, 248f, 120f)
                close()
                moveTo(200f, 96f)
                horizontalLineTo(40f)
                verticalLineToRelative(40f)
                arcToRelative(80.27f, 80.27f, 0f, false, false, 45.12f, 72f)
                horizontalLineToRelative(69.76f)
                arcTo(80.27f, 80.27f, 0f, false, false, 200f, 136f)
                close()
                moveToRelative(32f, 24f)
                arcToRelative(24f, 24f, 0f, false, false, -16f, -22.62f)
                verticalLineTo(136f)
                arcToRelative(95.78f, 95.78f, 0f, false, true, -1.2f, 15f)
                arcTo(24f, 24f, 0f, false, false, 232f, 128f)
                close()
            }
        }.build()
        return _Coffee!!
    }

@Suppress("ObjectPropertyName")
private var _Coffee: ImageVector? = null
