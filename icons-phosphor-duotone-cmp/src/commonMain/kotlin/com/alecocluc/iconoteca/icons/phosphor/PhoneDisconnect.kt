package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PhoneDisconnect: ImageVector
    get() {
        if (_PhoneDisconnect != null) {
            return _PhoneDisconnect!!
        }
        _PhoneDisconnect = ImageVector.Builder(
            name = "PhoneDisconnect",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(230f, 157f)
                arcToRelative(8f, 8f, 0f, false, true, -9.26f, 2.47f)
                lineTo(171.58f, 142f)
                arcToRelative(8f, 8f, 0f, false, true, -4.86f, -5.8f)
                lineToRelative(-6.21f, -29.74f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, -5.14f, -5.9f)
                arcToRelative(84.39f, 84.39f, 0f, false, false, -55.1f, 0.13f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, -5.12f, 6f)
                lineToRelative(-5.9f, 29.51f)
                arcTo(8f, 8f, 0f, false, true, 84.38f, 142f)
                lineTo(35.29f, 159.42f)
                arcTo(8f, 8f, 0f, false, true, 26f, 157f)
                curveToRelative(-14.6f, -18.83f, -13.26f, -43.83f, 4f, -61.12f)
                curveToRelative(53.11f, -53.11f, 142.77f, -53.11f, 195.88f, 0f)
                curveTo(243.23f, 113.12f, 244.57f, 138.12f, 230f, 157f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.59f, 90.13f)
                horizontalLineToRelative(0f)
                curveTo(175.44f, 34f, 80.56f, 34f, 24.41f, 90.13f)
                curveToRelative(-20f, 20f, -21.92f, 49.49f, -4.69f, 71.71f)
                arcTo(16f, 16f, 0f, false, false, 32.35f, 168f)
                arcToRelative(15.8f, 15.8f, 0f, false, false, 5.75f, -1.08f)
                lineToRelative(49f, -17.37f)
                lineToRelative(0.29f, -0.11f)
                arcToRelative(16f, 16f, 0f, false, false, 9.75f, -11.73f)
                lineToRelative(5.9f, -29.52f)
                arcToRelative(76.52f, 76.52f, 0f, false, true, 49.68f, -0.11f)
                horizontalLineToRelative(0f)
                lineToRelative(6.21f, 29.75f)
                arcToRelative(16f, 16f, 0f, false, false, 9.72f, 11.59f)
                lineToRelative(0.29f, 0.11f)
                lineToRelative(49f, 17.39f)
                arcToRelative(16f, 16f, 0f, false, false, 18.38f, -5.06f)
                curveTo(253.51f, 139.62f, 251.58f, 110.13f, 231.59f, 90.13f)
                close()
                moveTo(223.67f, 152f)
                lineToRelative(-0.3f, -0.12f)
                lineToRelative(-48.82f, -17.33f)
                lineToRelative(-6.21f, -29.74f)
                arcTo(16f, 16f, 0f, false, false, 158f, 93f)
                arcToRelative(92.56f, 92.56f, 0f, false, false, -60.34f, 0.13f)
                arcToRelative(16f, 16f, 0f, false, false, -10.32f, 12f)
                lineToRelative(-5.9f, 29.51f)
                lineTo(32.63f, 151.86f)
                curveToRelative(-0.1f, 0f, -0.17f, 0.13f, -0.27f, 0.17f)
                curveToRelative(-12.33f, -15.91f, -11f, -36.23f, 3.36f, -50.58f)
                curveToRelative(25f, -25f, 58.65f, -37.53f, 92.28f, -37.53f)
                reflectiveCurveToRelative(67.27f, 12.51f, 92.28f, 37.53f)
                curveTo(234.61f, 115.8f, 236f, 136.12f, 223.67f, 152f)
                close()
                moveToRelative(0.32f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 200f)
                close()
            }
        }.build()
        return _PhoneDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisconnect: ImageVector? = null
