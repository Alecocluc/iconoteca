package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PortableWifiOff: ImageVector
    get() {
        if (_PortableWifiOff != null) {
            return _PortableWifiOff!!
        }
        _PortableWifiOff = ImageVector.Builder(
            name = "PortableWifiOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.71f, 3.07f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(4.1f, 5.87f)
                curveTo(2.79f, 7.57f, 2f, 9.69f, 2f, 12f)
                curveToRelative(0f, 3.3f, 1.6f, 6.22f, 4.06f, 8.04f)
                curveToRelative(0.48f, 0.35f, 1.16f, 0.21f, 1.46f, -0.31f)
                curveToRelative(0.25f, -0.43f, 0.14f, -0.99f, -0.26f, -1.29f)
                curveTo(5.29f, 16.98f, 4f, 14.65f, 4f, 12f)
                curveToRelative(0f, -1.76f, 0.57f, -3.38f, 1.53f, -4.69f)
                lineToRelative(1.43f, 1.44f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 1.1f, 7.76f)
                curveToRelative(0.46f, 0.4f, 1.19f, 0.25f, 1.5f, -0.28f)
                lineToRelative(0.01f, -0.01f)
                curveToRelative(0.24f, -0.42f, 0.13f, -0.94f, -0.23f, -1.26f)
                arcTo(3.947f, 3.947f, 0f, false, true, 8f, 12f)
                curveToRelative(0f, -0.65f, 0.17f, -1.25f, 0.44f, -1.79f)
                lineToRelative(1.58f, 1.58f)
                lineTo(10f, 12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                lineToRelative(0.21f, -0.02f)
                lineToRelative(6.81f, 6.81f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(4.13f, 3.07f)
                curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0f)
                close()
                moveToRelative(15f, 10.75f)
                curveToRelative(0.18f, -0.57f, 0.29f, -1.19f, 0.29f, -1.82f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                curveToRelative(-0.63f, 0f, -1.25f, 0.11f, -1.82f, 0.29f)
                lineToRelative(1.72f, 1.72f)
                curveToRelative(0.03f, 0f, 0.06f, -0.01f, 0.1f, -0.01f)
                curveToRelative(2.21f, 0f, 4f, 1.79f, 4f, 4f)
                curveToRelative(0f, 0.04f, -0.01f, 0.07f, -0.01f, 0.11f)
                lineToRelative(1.72f, 1.71f)
                close()
                moveTo(12f, 4f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                curveToRelative(0f, 1.2f, -0.29f, 2.32f, -0.77f, 3.35f)
                lineToRelative(1.49f, 1.49f)
                arcTo(9.82f, 9.82f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-1.76f, 0f, -3.4f, 0.48f, -4.84f, 1.28f)
                lineToRelative(1.48f, 1.48f)
                curveTo(9.66f, 4.28f, 10.8f, 4f, 12f, 4f)
                close()
            }
        }.build()
        return _PortableWifiOff!!
    }

@Suppress("ObjectPropertyName")
private var _PortableWifiOff: ImageVector? = null
