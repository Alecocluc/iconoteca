package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandFist: ImageVector
    get() {
        if (_HandFist != null) {
            return _HandFist!!
        }
        _HandFist = ImageVector.Builder(
            name = "HandFist",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 112f)
                verticalLineToRelative(16f)
                arcToRelative(96f, 96f, 0f, false, true, -192f, 0f)
                verticalLineTo(88f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(24f)
                arcTo(24f, 24f, 0f, false, true, 224f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 80f)
                horizontalLineTo(184f)
                verticalLineTo(64f)
                arcToRelative(32f, 32f, 0f, false, false, -56f, -21.13f)
                arcTo(32f, 32f, 0f, false, false, 72.21f, 60.42f)
                arcTo(32f, 32f, 0f, false, false, 24f, 88f)
                verticalLineToRelative(40f)
                arcToRelative(104f, 104f, 0f, false, false, 208f, 0f)
                verticalLineTo(112f)
                arcTo(32f, 32f, 0f, false, false, 200f, 80f)
                close()
                moveTo(152f, 48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(80f)
                horizontalLineTo(136f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 152f, 48f)
                close()
                moveTo(88f, 64f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                close()
                moveTo(40f, 88f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                close()
                moveToRelative(176f, 40f)
                arcToRelative(88f, 88f, 0f, false, true, -175.92f, 3.75f)
                arcTo(31.93f, 31.93f, 0f, false, false, 80f, 125.13f)
                arcToRelative(31.93f, 31.93f, 0f, false, false, 44.58f, 3.35f)
                arcToRelative(32.21f, 32.21f, 0f, false, false, 11.8f, 11.44f)
                arcTo(47.88f, 47.88f, 0f, false, false, 120f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                close()
            }
        }.build()
        return _HandFist!!
    }

@Suppress("ObjectPropertyName")
private var _HandFist: ImageVector? = null
