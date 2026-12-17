package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandSwipeRight: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 140f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 24f, -8f, 40f, -8f, 40f)
                horizontalLineTo(56f)
                lineTo(26.68f, 166f)
                arcToRelative(20f, 20f, 0f, false, true, 34.64f, -20f)
                lineTo(80f, 176f)
                verticalLineTo(68f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 140f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 25.59f, -8.49f, 42.85f, -8.85f, 43.58f)
                arcTo(8f, 8f, 0f, false, true, 192f, 224f)
                arcToRelative(7.9f, 7.9f, 0f, false, true, -3.57f, -0.85f)
                arcToRelative(8f, 8f, 0f, false, true, -3.58f, -10.73f)
                curveToRelative(0.06f, -0.12f, 7.16f, -14.81f, 7.16f, -36.42f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -14.79f, 4.23f)
                lineToRelative(-18.68f, -30f)
                lineToRelative(-0.14f, -0.23f)
                arcTo(12f, 12f, 0f, true, false, 33.6f, 162f)
                lineTo(62.89f, 212f)
                arcTo(8f, 8f, 0f, true, true, 49.08f, 220f)
                lineToRelative(-29.32f, -50f)
                arcToRelative(28f, 28f, 0f, false, true, 48.41f, -28.17f)
                lineTo(72f, 148f)
                verticalLineTo(68f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineTo(98.7f)
                arcToRelative(28f, 28f, 0f, false, true, 38.65f, 16.69f)
                arcTo(28f, 28f, 0f, false, true, 208f, 140f)
                close()
                moveToRelative(37.66f, -89.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 11.32f)
                lineTo(220.68f, 48f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(52.69f)
                lineTo(202.34f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 245.66f, 50.34f)
                close()
            }
        }.build()
        return _HandSwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _HandSwipeRight: ImageVector? = null
