package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Watch: ImageVector
    get() {
        if (_Watch != null) {
            return _Watch!!
        }
        _Watch = ImageVector.Builder(
            name = "Watch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 128f)
                arcToRelative(77.92f, 77.92f, 0f, false, false, -32.53f, -63.31f)
                lineTo(167.1f, 29.5f)
                arcTo(14f, 14f, 0f, false, false, 153.32f, 18f)
                horizontalLineTo(102.68f)
                arcTo(14f, 14f, 0f, false, false, 88.9f, 29.5f)
                lineTo(82.53f, 64.69f)
                arcToRelative(77.87f, 77.87f, 0f, false, false, 0f, 126.62f)
                lineTo(88.9f, 226.5f)
                arcTo(14f, 14f, 0f, false, false, 102.68f, 238f)
                horizontalLineToRelative(50.64f)
                arcToRelative(14f, 14f, 0f, false, false, 13.78f, -11.5f)
                lineToRelative(6.37f, -35.19f)
                arcTo(77.92f, 77.92f, 0f, false, false, 206f, 128f)
                close()
                moveTo(100.71f, 31.64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -1.64f)
                horizontalLineToRelative(50.64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.64f)
                lineToRelative(4.56f, 25.19f)
                arcToRelative(77.68f, 77.68f, 0f, false, false, -63.7f, 0f)
                close()
                moveToRelative(54.58f, 192.72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 1.64f)
                horizontalLineTo(102.68f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -1.64f)
                lineToRelative(-4.56f, -25.19f)
                arcToRelative(77.68f, 77.68f, 0f, false, false, 63.7f, 0f)
                close()
                moveTo(128f, 194f)
                arcToRelative(66f, 66f, 0f, true, true, 66f, -66f)
                arcTo(66.08f, 66.08f, 0f, false, true, 128f, 194f)
                close()
                moveToRelative(46f, -66f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(34f)
                horizontalLineToRelative(34f)
                arcTo(6f, 6f, 0f, false, true, 174f, 128f)
                close()
            }
        }.build()
        return _Watch!!
    }

@Suppress("ObjectPropertyName")
private var _Watch: ImageVector? = null
