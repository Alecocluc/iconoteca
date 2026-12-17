package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PhoneDisconnect: ImageVector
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
            ) {
                moveTo(230.19f, 91.55f)
                horizontalLineToRelative(0f)
                curveToRelative(-55.39f, -55.4f, -149f, -55.4f, -204.38f, 0f)
                curveTo(6.56f, 110.82f, 4.7f, 139.22f, 21.29f, 160.61f)
                arcTo(14f, 14f, 0f, false, false, 37.39f, 165f)
                lineToRelative(49f, -17.38f)
                lineToRelative(0.22f, -0.09f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, 8.53f, -10.25f)
                lineToRelative(5.9f, -29.52f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, 1.21f, -1.47f)
                arcToRelative(78.53f, 78.53f, 0f, false, true, 51.18f, -0.11f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, 1.22f, 1.45f)
                lineToRelative(6.21f, 29.75f)
                arcToRelative(14f, 14f, 0f, false, false, 8.5f, 10.14f)
                lineToRelative(0.23f, 0.08f)
                lineToRelative(49f, 17.4f)
                arcToRelative(14f, 14f, 0f, false, false, 16.1f, -4.42f)
                curveTo(251.3f, 139.22f, 249.44f, 110.82f, 230.19f, 91.55f)
                close()
                moveToRelative(-5f, 61.71f)
                arcToRelative(2f, 2f, 0f, false, true, -2.29f, 0.58f)
                lineToRelative(-0.22f, -0.09f)
                lineToRelative(-49f, -17.38f)
                arcTo(2f, 2f, 0f, false, true, 172.6f, 135f)
                lineToRelative(-6.22f, -29.74f)
                arcToRelative(14f, 14f, 0f, false, false, -9.06f, -10.35f)
                arcToRelative(90.53f, 90.53f, 0f, false, false, -59f, 0.13f)
                arcToRelative(14f, 14f, 0f, false, false, -9f, 10.45f)
                lineTo(83.37f, 135f)
                arcToRelative(2f, 2f, 0f, false, true, -1.15f, 1.44f)
                lineTo(33.28f, 153.75f)
                lineToRelative(-0.22f, 0.09f)
                arcToRelative(2f, 2f, 0f, false, true, -2.29f, -0.58f)
                curveToRelative(-13f, -16.74f, -11.56f, -38.12f, 3.53f, -53.22f)
                curveToRelative(25.39f, -25.4f, 59.55f, -38.1f, 93.7f, -38.1f)
                reflectiveCurveToRelative(68.31f, 12.7f, 93.7f, 38.1f)
                curveTo(236.79f, 115.14f, 238.21f, 136.52f, 225.23f, 153.26f)
                close()
                moveTo(222f, 200f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 200f)
                close()
            }
        }.build()
        return _PhoneDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisconnect: ImageVector? = null
