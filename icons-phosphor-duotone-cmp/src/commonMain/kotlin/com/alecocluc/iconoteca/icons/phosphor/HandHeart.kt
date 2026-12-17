package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandHeart: ImageVector
    get() {
        if (_HandHeart != null) {
            return _HandHeart!!
        }
        _HandHeart = ImageVector.Builder(
            name = "HandHeart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(16f, 152f)
                horizontalLineTo(48f)
                verticalLineToRelative(56f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, true, 16f, 152f)
                close()
                moveTo(192.54f, 40f)
                arcTo(39.12f, 39.12f, 0f, false, false, 156f, 64f)
                arcToRelative(39.12f, 39.12f, 0f, false, false, -36.54f, -24f)
                curveTo(97.67f, 40f, 80f, 58.31f, 80f, 80f)
                curveToRelative(0f, 14.56f, 7f, 27.71f, 16.73f, 40f)
                horizontalLineTo(140f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                horizontalLineToRelative(4f)
                lineToRelative(37.78f, -8.68f)
                curveTo(203.82f, 135.07f, 232f, 109.23f, 232f, 80f)
                curveTo(232f, 58.31f, 214.33f, 40f, 192.54f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.33f, 141.06f)
                arcToRelative(24.34f, 24.34f, 0f, false, false, -18.61f, -4.77f)
                curveTo(230.5f, 117.33f, 240f, 98.48f, 240f, 80f)
                curveToRelative(0f, -26.47f, -21.29f, -48f, -47.46f, -48f)
                arcTo(47.58f, 47.58f, 0f, false, false, 156f, 48.75f)
                arcTo(47.58f, 47.58f, 0f, false, false, 119.46f, 32f)
                curveTo(93.29f, 32f, 72f, 53.53f, 72f, 80f)
                curveToRelative(0f, 11f, 3.24f, 21.69f, 10.06f, 33f)
                arcToRelative(31.87f, 31.87f, 0f, false, false, -14.75f, 8.4f)
                lineTo(44.69f, 144f)
                horizontalLineTo(16f)
                arcTo(16f, 16f, 0f, false, false, 0f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(120f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 1.94f, -0.24f)
                lineToRelative(64f, -16f)
                arcToRelative(6.94f, 6.94f, 0f, false, false, 1.19f, -0.4f)
                lineTo(226f, 182.82f)
                lineToRelative(0.44f, -0.2f)
                arcToRelative(24.6f, 24.6f, 0f, false, false, 3.93f, -41.56f)
                close()
                moveTo(119.46f, 48f)
                arcTo(31.15f, 31.15f, 0f, false, true, 148.6f, 67f)
                arcToRelative(8f, 8f, 0f, false, false, 14.8f, 0f)
                arcToRelative(31.15f, 31.15f, 0f, false, true, 29.14f, -19f)
                curveTo(209.59f, 48f, 224f, 62.65f, 224f, 80f)
                curveToRelative(0f, 19.51f, -15.79f, 41.58f, -45.66f, 63.9f)
                lineToRelative(-11.09f, 2.55f)
                arcTo(28f, 28f, 0f, false, false, 140f, 112f)
                horizontalLineTo(100.68f)
                curveTo(92.05f, 100.36f, 88f, 90.12f, 88f, 80f)
                curveTo(88f, 62.65f, 102.41f, 48f, 119.46f, 48f)
                close()
                moveTo(16f, 160f)
                horizontalLineTo(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(16f)
                close()
                moveToRelative(203.43f, 8.21f)
                lineToRelative(-38f, 16.18f)
                lineTo(119f, 200f)
                horizontalLineTo(56f)
                verticalLineTo(155.31f)
                lineToRelative(22.63f, -22.62f)
                arcTo(15.86f, 15.86f, 0f, false, true, 89.94f, 128f)
                horizontalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(8.32f, 8.32f, 0f, false, false, 1.79f, -0.2f)
                lineToRelative(67f, -15.41f)
                lineToRelative(0.31f, -0.08f)
                arcToRelative(8.6f, 8.6f, 0f, false, true, 6.3f, 15.9f)
                close()
            }
        }.build()
        return _HandHeart!!
    }

@Suppress("ObjectPropertyName")
private var _HandHeart: ImageVector? = null
