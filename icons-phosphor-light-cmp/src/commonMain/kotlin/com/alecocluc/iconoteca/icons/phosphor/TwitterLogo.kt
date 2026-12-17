package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TwitterLogo: ImageVector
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
                moveTo(245.54f, 69.71f)
                arcTo(6f, 6f, 0f, false, false, 240f, 66f)
                horizontalLineTo(208.4f)
                arcToRelative(46.6f, 46.6f, 0f, false, false, -40.33f, -24f)
                arcToRelative(44.93f, 44.93f, 0f, false, false, -32.31f, 13.12f)
                arcTo(45.92f, 45.92f, 0f, false, false, 122f, 88f)
                verticalLineToRelative(8.66f)
                curveToRelative(-42f, -10f, -76.6f, -44.52f, -77f, -44.88f)
                arcTo(6f, 6f, 0f, false, false, 34.8f, 55.46f)
                curveToRelative(-4.25f, 47.22f, 9.42f, 78.75f, 21.64f, 96.89f)
                arcToRelative(107.71f, 107.71f, 0f, false, false, 23.07f, 25f)
                curveToRelative(-15.49f, 19f, -41.34f, 28.89f, -41.62f, 29f)
                arcToRelative(6f, 6f, 0f, false, false, -2.88f, 9f)
                curveTo(36f, 216.83f, 45.78f, 230f, 80f, 230f)
                curveToRelative(69.88f, 0f, 128.23f, -54f, 133.82f, -123.34f)
                lineToRelative(30.42f, -30.41f)
                arcTo(6f, 6f, 0f, false, false, 245.54f, 69.71f)
                close()
                moveTo(203.76f, 99.76f)
                arcToRelative(6f, 6f, 0f, false, false, -1.75f, 3.86f)
                curveTo(197.93f, 167.76f, 144.33f, 218f, 80f, 218f)
                curveToRelative(-14f, 0f, -22.76f, -2.41f, -28.06f, -4.8f)
                curveToRelative(11.3f, -5.68f, 29.72f, -16.88f, 41.05f, -33.87f)
                arcToRelative(6f, 6f, 0f, false, false, 0.85f, -4.67f)
                arcTo(6f, 6f, 0f, false, false, 91f, 170.82f)
                curveToRelative(-0.13f, -0.08f, -13.13f, -7.86f, -25f, -25.72f)
                curveTo(52f, 124f, 45.31f, 98.43f, 46f, 68.88f)
                curveToRelative(14.88f, 12.6f, 45.57f, 35.09f, 81f, 41f)
                arcToRelative(6f, 6f, 0f, false, false, 7f, -5.92f)
                verticalLineTo(88f)
                arcToRelative(34f, 34f, 0f, false, true, 10.19f, -24.34f)
                arcTo(33.05f, 33.05f, 0f, false, true, 167.93f, 54f)
                curveToRelative(13.43f, 0.17f, 26f, 8.37f, 31.24f, 20.4f)
                arcToRelative(6f, 6f, 0f, false, false, 5.5f, 3.6f)
                horizontalLineToRelative(20.84f)
                close()
            }
        }.build()
        return _TwitterLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitterLogo: ImageVector? = null
