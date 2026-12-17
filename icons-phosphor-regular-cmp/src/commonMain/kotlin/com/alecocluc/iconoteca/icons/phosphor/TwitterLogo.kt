package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.TwitterLogo: ImageVector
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
            ) {
                moveTo(247.39f, 68.94f)
                arcTo(8f, 8f, 0f, false, false, 240f, 64f)
                horizontalLineTo(209.57f)
                arcTo(48.66f, 48.66f, 0f, false, false, 168.1f, 40f)
                arcToRelative(46.91f, 46.91f, 0f, false, false, -33.75f, 13.7f)
                arcTo(47.9f, 47.9f, 0f, false, false, 120f, 88f)
                verticalLineToRelative(6.09f)
                curveTo(79.74f, 83.47f, 46.81f, 50.72f, 46.46f, 50.37f)
                arcToRelative(8f, 8f, 0f, false, false, -13.65f, 4.92f)
                curveToRelative(-4.31f, 47.79f, 9.57f, 79.77f, 22f, 98.18f)
                arcToRelative(110.93f, 110.93f, 0f, false, false, 21.88f, 24.2f)
                curveToRelative(-15.23f, 17.53f, -39.21f, 26.74f, -39.47f, 26.84f)
                arcToRelative(8f, 8f, 0f, false, false, -3.85f, 11.93f)
                curveToRelative(0.75f, 1.12f, 3.75f, 5.05f, 11.08f, 8.72f)
                curveTo(53.51f, 229.7f, 65.48f, 232f, 80f, 232f)
                curveToRelative(70.67f, 0f, 129.72f, -54.42f, 135.75f, -124.44f)
                lineToRelative(29.91f, -29.9f)
                arcTo(8f, 8f, 0f, false, false, 247.39f, 68.94f)
                close()
                moveToRelative(-45f, 29.41f)
                arcToRelative(8f, 8f, 0f, false, false, -2.32f, 5.14f)
                curveTo(196f, 166.58f, 143.28f, 216f, 80f, 216f)
                curveToRelative(-10.56f, 0f, -18f, -1.4f, -23.22f, -3.08f)
                curveToRelative(11.51f, -6.25f, 27.56f, -17f, 37.88f, -32.48f)
                arcTo(8f, 8f, 0f, false, false, 92f, 169.08f)
                curveToRelative(-0.47f, -0.27f, -43.91f, -26.34f, -44f, -96f)
                curveToRelative(16f, 13f, 45.25f, 33.17f, 78.67f, 38.79f)
                arcTo(8f, 8f, 0f, false, false, 136f, 104f)
                verticalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, true, 9.6f, -22.92f)
                arcTo(30.94f, 30.94f, 0f, false, true, 167.9f, 56f)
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
