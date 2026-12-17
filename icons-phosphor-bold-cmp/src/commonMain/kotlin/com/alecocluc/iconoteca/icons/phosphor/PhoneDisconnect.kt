package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PhoneDisconnect: ImageVector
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
                moveTo(234.39f, 87.29f)
                curveToRelative(-57.67f, -57.72f, -155.11f, -57.72f, -212.78f, 0f)
                curveToRelative(-21.45f, 21.47f, -23.52f, 53.13f, -5f, 77f)
                arcToRelative(20f, 20f, 0f, false, false, 22.92f, 6.37f)
                lineTo(88.4f, 153.29f)
                lineToRelative(0.45f, -0.16f)
                arcTo(20f, 20f, 0f, false, false, 101f, 138.47f)
                lineToRelative(5.44f, -27.24f)
                arcToRelative(72.48f, 72.48f, 0f, false, true, 42.76f, -0.09f)
                lineTo(155f, 138.62f)
                arcToRelative(20f, 20f, 0f, false, false, 12.14f, 14.49f)
                lineToRelative(0.45f, 0.17f)
                lineToRelative(48.94f, 17.37f)
                arcToRelative(20f, 20f, 0f, false, false, 22.91f, -6.37f)
                curveTo(257.91f, 140.42f, 255.84f, 108.76f, 234.39f, 87.29f)
                close()
                moveToRelative(-12.23f, 59.9f)
                lineTo(178f, 131.5f)
                lineTo(172.24f, 104f)
                arcToRelative(20f, 20f, 0f, false, false, -13f, -14.8f)
                arcToRelative(96.49f, 96.49f, 0f, false, false, -62.94f, 0.14f)
                arcTo(20f, 20f, 0f, false, false, 83.4f, 104.24f)
                lineTo(78f, 131.53f)
                lineTo(33.84f, 147.19f)
                curveToRelative(-9.16f, -13.85f, -7.41f, -30.77f, 4.73f, -42.92f)
                curveTo(62.81f, 80f, 95.41f, 67.88f, 128f, 67.88f)
                reflectiveCurveTo(193.19f, 80f, 217.43f, 104.27f)
                curveTo(229.57f, 116.42f, 231.32f, 133.35f, 222.16f, 147.19f)
                close()
                moveTo(228f, 200f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 200f)
                close()
            }
        }.build()
        return _PhoneDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisconnect: ImageVector? = null
