package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Coffee: ImageVector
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
                moveTo(212f, 76f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(100.24f, 100.24f, 0f, false, false, 26.73f, 68f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(193.27f)
                arcToRelative(100.75f, 100.75f, 0f, false, false, 20f, -32f)
                arcTo(44f, 44f, 0f, false, false, 256f, 128f)
                verticalLineToRelative(-8f)
                arcTo(44.05f, 44.05f, 0f, false, false, 212f, 76f)
                close()
                moveToRelative(-16f, 60f)
                arcToRelative(76.27f, 76.27f, 0f, false, true, -42f, 68f)
                horizontalLineTo(86f)
                arcToRelative(76.27f, 76.27f, 0f, false, true, -42f, -68f)
                verticalLineTo(100f)
                horizontalLineTo(196f)
                close()
                moveToRelative(36f, -8f)
                arcToRelative(20f, 20f, 0f, false, true, -12.57f, 18.55f)
                arcTo(97.17f, 97.17f, 0f, false, false, 220f, 136f)
                verticalLineTo(101.68f)
                arcTo(20f, 20f, 0f, false, true, 232f, 120f)
                close()
                moveTo(68f, 48f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(40f, 0f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(40f, 0f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _Coffee!!
    }

@Suppress("ObjectPropertyName")
private var _Coffee: ImageVector? = null
