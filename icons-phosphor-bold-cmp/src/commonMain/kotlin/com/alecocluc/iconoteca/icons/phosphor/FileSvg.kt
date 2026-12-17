package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileSvg: ImageVector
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
            ) {
                moveTo(48f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, true, false, 24f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.48f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(68f)
                arcTo(12f, 12f, 0f, false, false, 48f, 120f)
                close()
                moveTo(183f, 80f)
                horizontalLineTo(160f)
                verticalLineTo(57f)
                close()
                moveTo(87.78f, 196.8f)
                arcToRelative(24.72f, 24.72f, 0f, false, true, -10.94f, 18f)
                curveToRelative(-6f, 4f, -13.27f, 5.15f, -19.74f, 5.15f)
                arcToRelative(63.75f, 63.75f, 0f, false, true, -16.23f, -2.21f)
                arcToRelative(12f, 12f, 0f, true, true, 6.46f, -23.11f)
                curveToRelative(6.82f, 1.85f, 15f, 1.61f, 16.39f, 0.06f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, 0.21f, -0.71f)
                curveToRelative(-1.94f, -1.23f, -6.82f, -2.64f, -9.88f, -3.53f)
                curveToRelative(-5.39f, -1.56f, -11f, -3.17f, -15.75f, -6.26f)
                curveToRelative(-7.62f, -4.92f, -11.21f, -12.45f, -10.1f, -21.19f)
                arcToRelative(24.44f, 24.44f, 0f, false, true, 10.68f, -17.76f)
                curveToRelative(6.07f, -4.09f, 14.17f, -5.82f, 24.1f, -5.17f)
                arcTo(69f, 69f, 0f, false, true, 75f, 142f)
                arcToRelative(12f, 12f, 0f, false, true, -6.1f, 23.21f)
                curveToRelative(-6.35f, -1.63f, -13.61f, -1.51f, -16.07f, -0.33f)
                arcToRelative(79.69f, 79.69f, 0f, false, false, 7.92f, 2.59f)
                curveToRelative(5.47f, 1.58f, 11.67f, 3.37f, 16.8f, 6.82f)
                curveTo(85.33f, 179.53f, 89f, 187.53f, 87.78f, 196.8f)
                close()
                moveTo(155.3f, 156f)
                lineToRelative(-20f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -22.6f, 0f)
                lineToRelative(-20f, -56f)
                arcTo(12f, 12f, 0f, true, true, 115.3f, 148f)
                lineTo(124f, 172.3f)
                lineTo(132.7f, 148f)
                arcTo(12f, 12f, 0f, true, true, 155.3f, 156f)
                close()
                moveTo(224f, 188f)
                verticalLineToRelative(12.87f)
                arcToRelative(12f, 12f, 0f, false, true, -3.33f, 8.3f)
                arcTo(34f, 34f, 0f, false, true, 196f, 220f)
                curveToRelative(-19.85f, 0f, -36f, -17.94f, -36f, -40f)
                reflectiveCurveToRelative(16.15f, -40f, 36f, -40f)
                arcToRelative(33.39f, 33.39f, 0f, false, true, 18.71f, 5.8f)
                arcToRelative(12f, 12f, 0f, true, true, -13.42f, 19.89f)
                arcTo(9.39f, 9.39f, 0f, false, false, 196f, 164f)
                curveToRelative(-6.5f, 0f, -12f, 7.33f, -12f, 16f)
                reflectiveCurveToRelative(5.5f, 16f, 12f, 16f)
                arcToRelative(9f, 9f, 0f, false, false, 2.7f, -0.42f)
                arcTo(12f, 12f, 0f, false, true, 208f, 176f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, true, 224f, 188f)
                close()
            }
        }.build()
        return _FileSvg!!
    }

@Suppress("ObjectPropertyName")
private var _FileSvg: ImageVector? = null
