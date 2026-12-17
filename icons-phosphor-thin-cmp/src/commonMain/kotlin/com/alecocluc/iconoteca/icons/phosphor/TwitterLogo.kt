package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TwitterLogo: ImageVector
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
                moveTo(243.7f, 70.47f)
                arcTo(4f, 4f, 0f, false, false, 240f, 68f)
                horizontalLineTo(207.2f)
                arcToRelative(44.57f, 44.57f, 0f, false, false, -39.15f, -24f)
                arcToRelative(42.76f, 42.76f, 0f, false, false, -30.88f, 12.55f)
                arcTo(43.85f, 43.85f, 0f, false, false, 124f, 88f)
                verticalLineTo(99.16f)
                curveToRelative(-43.65f, -9.39f, -80f, -45.6f, -80.39f, -46f)
                arcToRelative(4f, 4f, 0f, false, false, -4.19f, -0.95f)
                arcToRelative(4f, 4f, 0f, false, false, -2.63f, 3.41f)
                curveToRelative(-4.2f, 46.62f, 9.27f, 77.71f, 21.31f, 95.59f)
                arcTo(103.68f, 103.68f, 0f, false, false, 82.35f, 177f)
                curveToRelative(-15.68f, 20.49f, -43.46f, 31.13f, -43.75f, 31.24f)
                arcToRelative(4f, 4f, 0f, false, false, -1.93f, 6f)
                curveToRelative(0.27f, 0.4f, 2.79f, 4f, 9.54f, 7.36f)
                curveTo(54.73f, 225.84f, 66.1f, 228f, 80f, 228f)
                curveToRelative(69.09f, 0f, 126.73f, -53.56f, 131.89f, -122.23f)
                lineToRelative(30.94f, -30.94f)
                arcTo(4f, 4f, 0f, false, false, 243.7f, 70.47f)
                close()
                moveToRelative(-38.53f, 30.7f)
                arcToRelative(4f, 4f, 0f, false, false, -1.16f, 2.58f)
                curveTo(199.85f, 168.94f, 145.38f, 220f, 80f, 220f)
                curveToRelative(-17.85f, 0f, -27.63f, -3.89f, -32.5f, -6.87f)
                curveToRelative(10.37f, -4.82f, 31.45f, -16.34f, 43.83f, -34.91f)
                arcToRelative(4f, 4f, 0f, false, false, 0.56f, -3.12f)
                arcTo(3.93f, 3.93f, 0f, false, false, 90f, 172.55f)
                curveToRelative(-0.13f, -0.08f, -13.39f, -8f, -25.52f, -26.15f)
                curveTo(54f, 130.71f, 42.39f, 104.11f, 44.19f, 64.65f)
                curveToRelative(13.17f, 11.62f, 45.48f, 37f, 83.15f, 43.3f)
                arcToRelative(4f, 4f, 0f, false, false, 4.66f, -4f)
                verticalLineTo(88f)
                arcToRelative(36f, 36f, 0f, false, true, 10.79f, -25.76f)
                arcTo(35f, 35f, 0f, false, true, 168f, 52f)
                curveToRelative(14.2f, 0.18f, 27.49f, 8.86f, 33.06f, 21.61f)
                arcTo(4f, 4f, 0f, false, false, 204.67f, 76f)
                horizontalLineToRelative(25.67f)
                close()
            }
        }.build()
        return _TwitterLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitterLogo: ImageVector? = null
