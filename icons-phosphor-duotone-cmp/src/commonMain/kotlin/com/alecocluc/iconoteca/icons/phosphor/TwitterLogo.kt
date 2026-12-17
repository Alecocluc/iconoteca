package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TwitterLogo: ImageVector
    get() {
        if (_TwitterLogo != null) {
            return _TwitterLogo!!
        }
        _TwitterLogo = ImageVector.Builder(
            name = "TwitterLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 72f)
                lineToRelative(-32f, 32f)
                curveToRelative(-4.26f, 66.84f, -60.08f, 120f, -128f, 120f)
                curveToRelative(-32f, 0f, -40f, -12f, -40f, -12f)
                reflectiveCurveToRelative(32f, -12f, 48f, -36f)
                curveToRelative(0f, 0f, -55.15f, -32f, -47.22f, -120f)
                curveToRelative(0f, 0f, 39.66f, 40f, 87.22f, 48f)
                verticalLineTo(88f)
                curveToRelative(0f, -22f, 18f, -40.27f, 40f, -40f)
                arcToRelative(40.74f, 40.74f, 0f, false, true, 36.67f, 24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.39f, 68.94f)
                arcTo(8f, 8f, 0f, false, false, 240f, 64f)
                horizontalLineTo(209.57f)
                arcTo(48.65f, 48.65f, 0f, false, false, 168.1f, 40f)
                arcToRelative(46.87f, 46.87f, 0f, false, false, -33.74f, 13.7f)
                arcTo(47.87f, 47.87f, 0f, false, false, 120f, 88f)
                verticalLineToRelative(6.09f)
                curveTo(79.74f, 83.47f, 46.81f, 50.72f, 46.46f, 50.37f)
                arcToRelative(8f, 8f, 0f, false, false, -13.65f, 4.92f)
                curveToRelative(-4.3f, 47.79f, 9.57f, 79.77f, 22f, 98.18f)
                arcToRelative(110.92f, 110.92f, 0f, false, false, 21.89f, 24.2f)
                curveTo(61.43f, 195.2f, 37.45f, 204.41f, 37.2f, 204.51f)
                arcToRelative(8f, 8f, 0f, false, false, -3.85f, 11.93f)
                curveToRelative(0.74f, 1.12f, 3.75f, 5.05f, 11.08f, 8.72f)
                curveTo(53.51f, 229.7f, 65.48f, 232f, 80f, 232f)
                curveToRelative(70.68f, 0f, 129.72f, -54.42f, 135.76f, -124.44f)
                lineToRelative(29.9f, -29.9f)
                arcTo(8f, 8f, 0f, false, false, 247.39f, 68.94f)
                close()
                moveToRelative(-45f, 29.41f)
                arcToRelative(8f, 8f, 0f, false, false, -2.32f, 5.14f)
                curveTo(196f, 166.58f, 143.28f, 216f, 80f, 216f)
                curveToRelative(-10.56f, 0f, -18f, -1.4f, -23.22f, -3.08f)
                curveToRelative(11.52f, -6.25f, 27.56f, -17f, 37.88f, -32.48f)
                arcToRelative(8f, 8f, 0f, false, false, -2.61f, -11.34f)
                curveToRelative(-0.13f, -0.08f, -12.86f, -7.74f, -24.48f, -25.29f)
                curveTo(54.54f, 124.11f, 48f, 100.38f, 48f, 73.09f)
                curveToRelative(16f, 13f, 45.25f, 33.18f, 78.69f, 38.8f)
                arcTo(8f, 8f, 0f, false, false, 136f, 104f)
                verticalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, true, 9.6f, -22.92f)
                arcTo(30.89f, 30.89f, 0f, false, true, 167.9f, 56f)
                curveToRelative(12.66f, 0.16f, 24.49f, 7.88f, 29.44f, 19.21f)
                arcTo(8f, 8f, 0f, false, false, 204.67f, 80f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _TwitterLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitterLogo: ImageVector? = null
