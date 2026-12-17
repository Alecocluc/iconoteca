package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Coins: ImageVector
    get() {
        if (_Coins != null) {
            return _Coins!!
        }
        _Coins = ImageVector.Builder(
            name = "Coins",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 93.11f)
                verticalLineTo(84f)
                curveToRelative(0f, -22.43f, -36.9f, -40f, -84f, -40f)
                reflectiveCurveTo(12f, 61.57f, 12f, 84f)
                verticalLineToRelative(40f)
                curveToRelative(0f, 19.14f, 26.86f, 34.72f, 64f, 38.89f)
                verticalLineTo(172f)
                curveToRelative(0f, 22.43f, 36.9f, 40f, 84f, 40f)
                reflectiveCurveToRelative(84f, -17.57f, 84f, -40f)
                verticalLineTo(132f)
                curveTo(244f, 113.12f, 217.87f, 97.37f, 180f, 93.11f)
                close()
                moveTo(236f, 132f)
                curveToRelative(0f, 15.45f, -30.54f, 32f, -76f, 32f)
                arcToRelative(165.71f, 165.71f, 0f, false, true, -28f, -2.34f)
                verticalLineToRelative(-1.39f)
                curveToRelative(28.61f, -6.31f, 48f, -20f, 48f, -36.27f)
                verticalLineTo(101.17f)
                curveTo(212.22f, 105f, 236f, 117.93f, 236f, 132f)
                close()
                moveTo(108.19f, 155.59f)
                quadTo(102.3f, 156f, 96f, 156f)
                curveToRelative(-5.47f, 0f, -10.72f, -0.25f, -15.73f, -0.69f)
                lineToRelative(-0.27f, 0f)
                horizontalLineToRelative(0f)
                curveToRelative(-4.16f, -0.38f, -8.16f, -0.9f, -12f, -1.56f)
                verticalLineTo(121.8f)
                arcTo(174.87f, 174.87f, 0f, false, false, 96f, 124f)
                arcToRelative(174.87f, 174.87f, 0f, false, false, 28f, -2.2f)
                verticalLineToRelative(31.92f)
                arcToRelative(155f, 155f, 0f, false, true, -15.52f, 1.85f)
                close()
                moveTo(172f, 101.32f)
                verticalLineTo(124f)
                curveToRelative(0f, 10.88f, -15.16f, 22.3f, -40f, 28.11f)
                verticalLineTo(120.27f)
                curveTo(149.63f, 116.38f, 163.75f, 109.69f, 172f, 101.32f)
                close()
                moveTo(96f, 52f)
                curveToRelative(45.46f, 0f, 76f, 16.55f, 76f, 32f)
                reflectiveCurveToRelative(-30.54f, 32f, -76f, 32f)
                reflectiveCurveTo(20f, 99.45f, 20f, 84f)
                reflectiveCurveTo(50.54f, 52f, 96f, 52f)
                close()
                moveTo(20f, 124f)
                verticalLineTo(101.32f)
                curveToRelative(8.25f, 8.37f, 22.37f, 15.06f, 40f, 19f)
                verticalLineToRelative(31.84f)
                curveTo(35.16f, 146.3f, 20f, 134.88f, 20f, 124f)
                close()
                moveToRelative(64f, 48f)
                verticalLineToRelative(-8.4f)
                curveToRelative(3.91f, 0.26f, 7.92f, 0.4f, 12f, 0.4f)
                reflectiveCurveToRelative(8.06f, -0.14f, 12f, -0.39f)
                arcToRelative(123.93f, 123.93f, 0f, false, false, 16f, 4.63f)
                verticalLineToRelative(31.87f)
                curveTo(99.16f, 194.3f, 84f, 182.88f, 84f, 172f)
                close()
                moveToRelative(48f, 29.72f)
                verticalLineTo(169.77f)
                arcTo(174.48f, 174.48f, 0f, false, false, 160f, 172f)
                arcToRelative(174.87f, 174.87f, 0f, false, false, 28f, -2.2f)
                verticalLineToRelative(31.92f)
                arcToRelative(173.07f, 173.07f, 0f, false, true, -56f, 0f)
                close()
                moveTo(236f, 172f)
                curveToRelative(0f, 10.88f, -15.16f, 22.3f, -40f, 28.11f)
                verticalLineTo(168.27f)
                curveToRelative(17.63f, -3.89f, 31.75f, -10.58f, 40f, -19f)
                close()
            }
        }.build()
        return _Coins!!
    }

@Suppress("ObjectPropertyName")
private var _Coins: ImageVector? = null
