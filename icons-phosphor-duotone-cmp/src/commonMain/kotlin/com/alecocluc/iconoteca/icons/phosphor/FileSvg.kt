package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileSvg: ImageVector
    get() {
        if (_FileSvg != null) {
            return _FileSvg!!
        }
        _FileSvg = ImageVector.Builder(
            name = "FileSvg",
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
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
                moveToRelative(-72.18f, 145f)
                arcToRelative(20.82f, 20.82f, 0f, false, true, -9.19f, 15.23f)
                curveTo(73.44f, 215f, 67f, 216f, 61.14f, 216f)
                arcTo(61.23f, 61.23f, 0f, false, true, 46f, 214f)
                arcToRelative(8f, 8f, 0f, false, true, 4.3f, -15.41f)
                curveToRelative(4.38f, 1.2f, 14.95f, 2.7f, 19.55f, -0.36f)
                curveToRelative(0.88f, -0.59f, 1.83f, -1.52f, 2.14f, -3.93f)
                curveToRelative(0.35f, -2.67f, -0.71f, -4.1f, -12.78f, -7.59f)
                curveToRelative(-9.35f, -2.7f, -25f, -7.23f, -23f, -23.11f)
                arcToRelative(20.55f, 20.55f, 0f, false, true, 9f, -14.95f)
                curveToRelative(11.84f, -8f, 30.72f, -3.31f, 32.83f, -2.76f)
                arcToRelative(8f, 8f, 0f, false, true, -4.07f, 15.48f)
                curveToRelative(-4.48f, -1.17f, -15.23f, -2.56f, -19.83f, 0.56f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -2f, 3.67f)
                curveToRelative(-0.11f, 0.9f, -0.14f, 1.09f, 1.12f, 1.9f)
                curveToRelative(2.31f, 1.49f, 6.44f, 2.68f, 10.45f, 3.84f)
                curveTo(73.5f, 174.17f, 90.06f, 179f, 87.82f, 196.31f)
                close()
                moveToRelative(63.72f, -41.62f)
                lineToRelative(-20f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -15.07f, 0f)
                lineToRelative(-20f, -56f)
                arcToRelative(8f, 8f, 0f, true, true, 15.06f, -5.38f)
                lineTo(124f, 184.21f)
                lineToRelative(12.46f, -34.9f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, 5.38f)
                close()
                moveTo(216f, 184f)
                verticalLineToRelative(16.87f)
                arcToRelative(8f, 8f, 0f, false, true, -2.22f, 5.53f)
                arcTo(30.06f, 30.06f, 0f, false, true, 192f, 216f)
                curveToRelative(-17.64f, 0f, -32f, -16.15f, -32f, -36f)
                reflectiveCurveToRelative(14.36f, -36f, 32f, -36f)
                arcToRelative(29.38f, 29.38f, 0f, false, true, 16.48f, 5.12f)
                arcToRelative(8f, 8f, 0f, false, true, -8.95f, 13.26f)
                arcTo(13.27f, 13.27f, 0f, false, false, 192f, 160f)
                curveToRelative(-8.82f, 0f, -16f, 9f, -16f, 20f)
                reflectiveCurveToRelative(7.18f, 20f, 16f, 20f)
                arcToRelative(13.38f, 13.38f, 0f, false, false, 8f, -2.71f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 216f, 184f)
                close()
            }
        }.build()
        return _FileSvg!!
    }

@Suppress("ObjectPropertyName")
private var _FileSvg: ImageVector? = null
