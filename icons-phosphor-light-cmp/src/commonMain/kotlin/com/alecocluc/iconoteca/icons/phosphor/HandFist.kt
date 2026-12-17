package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandFist: ImageVector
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
            ) {
                moveTo(200f, 82f)
                horizontalLineTo(182f)
                verticalLineTo(64f)
                arcToRelative(30f, 30f, 0f, false, false, -54f, -18f)
                arcTo(30f, 30f, 0f, false, false, 74f, 64f)
                verticalLineToRelative(0f)
                arcTo(30f, 30f, 0f, false, false, 26f, 88f)
                verticalLineToRelative(40f)
                arcToRelative(102f, 102f, 0f, false, false, 204f, 0f)
                verticalLineTo(112f)
                arcTo(30f, 30f, 0f, false, false, 200f, 82f)
                close()
                moveTo(152f, 46f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineTo(82f)
                horizontalLineTo(136f)
                arcToRelative(14.71f, 14.71f, 0f, false, false, -2f, 0.16f)
                verticalLineTo(64f)
                arcTo(18f, 18f, 0f, false, true, 152f, 46f)
                close()
                moveTo(86f, 64f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                close()
                moveTo(38f, 88f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                close()
                moveToRelative(180f, 40f)
                arcToRelative(90f, 90f, 0f, false, true, -180f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(30f, 30f, 0f, false, false, 42f, -6f)
                arcToRelative(30f, 30f, 0f, false, false, 45.12f, 3.3f)
                arcTo(30.18f, 30.18f, 0f, false, false, 140f, 139.51f)
                arcTo(45.92f, 45.92f, 0f, false, false, 122f, 176f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, -34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(152f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(64f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                close()
            }
        }.build()
        return _HandFist!!
    }

@Suppress("ObjectPropertyName")
private var _HandFist: ImageVector? = null
