package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Football: ImageVector
    get() {
        if (_Football != null) {
            return _Football!!
        }
        _Football = ImageVector.Builder(
            name = "Football",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(222.5f, 110.56f)
                curveToRelative(-3.32f, 25.23f, -13f, 53f, -36f, 75.95f)
                reflectiveCurveToRelative(-50.72f, 32.67f, -75.95f, 36f)
                horizontalLineToRelative(0f)
                lineTo(33.5f, 145.44f)
                horizontalLineToRelative(0f)
                curveToRelative(3.32f, -25.23f, 13f, -53f, 36f, -75.95f)
                reflectiveCurveToRelative(50.72f, -32.67f, 76f, -36f)
                lineToRelative(77.06f, 77.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.06f, 53.89f)
                arcToRelative(32.92f, 32.92f, 0f, false, false, -26.95f, -26.95f)
                curveToRelative(-32.37f, -5.49f, -93.39f, -8f, -138.27f, 36.9f)
                reflectiveCurveToRelative(-42.39f, 105.9f, -36.9f, 138.27f)
                arcToRelative(32.92f, 32.92f, 0f, false, false, 27f, 26.95f)
                arcTo(206.58f, 206.58f, 0f, false, false, 88.27f, 232f)
                curveToRelative(32.09f, 0f, 72.05f, -8f, 103.89f, -39.84f)
                curveTo(237.05f, 147.28f, 234.55f, 86.26f, 229.06f, 53.89f)
                close()
                moveToRelative(-61.61f, -14f)
                arcToRelative(192f, 192f, 0f, false, true, 32f, 2.8f)
                arcTo(16.94f, 16.94f, 0f, false, true, 213.3f, 56.56f)
                arcTo(188.59f, 188.59f, 0f, false, true, 216f, 92.78f)
                lineTo(163.21f, 40f)
                curveTo(164.61f, 39.92f, 166f, 39.9f, 167.45f, 39.9f)
                close()
                moveTo(56.56f, 213.3f)
                arcTo(16.94f, 16.94f, 0f, false, true, 42.7f, 199.44f)
                arcTo(188.59f, 188.59f, 0f, false, true, 40f, 163.22f)
                lineTo(92.78f, 216f)
                arcTo(187.79f, 187.79f, 0f, false, true, 56.56f, 213.3f)
                close()
                moveToRelative(124.3f, -32.44f)
                curveToRelative(-11.61f, 11.6f, -33.27f, 27.73f, -67.37f, 33.27f)
                lineTo(41.87f, 142.51f)
                curveToRelative(5.54f, -34.1f, 21.67f, -55.76f, 33.27f, -67.37f)
                reflectiveCurveTo(108.4f, 47.4f, 142.5f, 41.86f)
                lineToRelative(71.63f, 71.63f)
                curveTo(208.59f, 147.59f, 192.46f, 169.25f, 180.86f, 180.86f)
                close()
                moveToRelative(-15.22f, -90.5f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.31f)
                lineTo(151.3f, 116f)
                lineToRelative(6.34f, 6.34f)
                arcToRelative(8f, 8f, 0f, true, true, -11.31f, 11.3f)
                lineTo(140f, 127.31f)
                lineTo(127.31f, 140f)
                lineToRelative(6.34f, 6.34f)
                arcToRelative(8f, 8f, 0f, true, true, -11.3f, 11.31f)
                lineTo(116f, 151.3f)
                lineToRelative(-14.34f, 14.34f)
                arcToRelative(8f, 8f, 0f, true, true, -11.31f, -11.31f)
                lineTo(104.7f, 140f)
                lineToRelative(-6.34f, -6.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, -11.3f)
                lineToRelative(6.34f, 6.34f)
                lineTo(128.69f, 116f)
                lineToRelative(-6.34f, -6.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.3f, -11.31f)
                lineTo(140f, 104.7f)
                lineToRelative(14.34f, -14.34f)
                arcTo(8f, 8f, 0f, false, true, 165.64f, 90.36f)
                close()
            }
        }.build()
        return _Football!!
    }

@Suppress("ObjectPropertyName")
private var _Football: ImageVector? = null
