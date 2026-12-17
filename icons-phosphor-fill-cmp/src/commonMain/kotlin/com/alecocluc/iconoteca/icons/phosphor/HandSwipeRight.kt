package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HandSwipeRight: ImageVector
    get() {
        if (_HandSwipeRight != null) {
            return _HandSwipeRight!!
        }
        _HandSwipeRight = ImageVector.Builder(
            name = "HandSwipeRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 128f)
                verticalLineToRelative(50.93f)
                curveToRelative(0f, 25.59f, -8.48f, 39.93f, -8.84f, 40.65f)
                arcTo(8f, 8f, 0f, false, true, 192f, 224f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -6.9f, -3.95f)
                lineTo(18.15f, 160f)
                arcToRelative(16f, 16f, 0f, false, true, 6.53f, -22.23f)
                curveToRelative(7.66f, -4f, 17.1f, -0.84f, 21.4f, 6.62f)
                lineToRelative(21f, 36.44f)
                arcToRelative(6.09f, 6.09f, 0f, false, false, 6f, 3.09f)
                lineToRelative(0.12f, 0f)
                arcTo(8.19f, 8.19f, 0f, false, false, 80f, 175.74f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 96.77f, 40f)
                curveToRelative(8.61f, 0.4f, 15.23f, 7.82f, 15.23f, 16.43f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, 8f)
                arcToRelative(8.17f, 8.17f, 0f, false, false, 7.47f, -8.25f)
                verticalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, true, 16.77f, -16f)
                curveToRelative(8.61f, 0.4f, 15.23f, 7.82f, 15.23f, 16.43f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, 8f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, 7.47f, -8.25f)
                verticalLineToRelative(-7.28f)
                curveToRelative(0f, -8.61f, 6.62f, -16f, 15.23f, -16.43f)
                arcTo(16f, 16f, 0f, false, true, 208f, 128f)
                close()
                moveToRelative(37.66f, -77.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(220.69f, 48f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(52.69f)
                lineTo(202.34f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 245.66f, 50.34f)
                close()
            }
        }.build()
        return _HandSwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _HandSwipeRight: ImageVector? = null
