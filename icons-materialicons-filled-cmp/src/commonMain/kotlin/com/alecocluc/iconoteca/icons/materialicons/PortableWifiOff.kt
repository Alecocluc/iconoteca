package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PortableWifiOff: ImageVector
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
                moveTo(17.56f, 14.24f)
                curveToRelative(0.28f, -0.69f, 0.44f, -1.45f, 0.44f, -2.24f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                curveToRelative(-0.79f, 0f, -1.55f, 0.16f, -2.24f, 0.44f)
                lineToRelative(1.62f, 1.62f)
                curveToRelative(0.2f, -0.03f, 0.41f, -0.06f, 0.62f, -0.06f)
                arcToRelative(3.999f, 3.999f, 0f, false, true, 3.95f, 4.63f)
                lineToRelative(1.61f, 1.61f)
                close()
                moveTo(12f, 4f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                curveToRelative(0f, 1.35f, -0.35f, 2.62f, -0.95f, 3.74f)
                lineToRelative(1.47f, 1.47f)
                arcTo(9.86f, 9.86f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-1.91f, 0f, -3.69f, 0.55f, -5.21f, 1.47f)
                lineToRelative(1.46f, 1.46f)
                curveTo(9.37f, 4.34f, 10.65f, 4f, 12f, 4f)
                close()
                moveTo(3.27f, 2.5f)
                lineTo(2f, 3.77f)
                lineToRelative(2.1f, 2.1f)
                curveTo(2.79f, 7.57f, 2f, 9.69f, 2f, 12f)
                curveToRelative(0f, 3.7f, 2.01f, 6.92f, 4.99f, 8.65f)
                lineToRelative(1f, -1.73f)
                curveTo(5.61f, 17.53f, 4f, 14.96f, 4f, 12f)
                curveToRelative(0f, -1.76f, 0.57f, -3.38f, 1.53f, -4.69f)
                lineToRelative(1.43f, 1.44f)
                curveTo(6.36f, 9.68f, 6f, 10.8f, 6f, 12f)
                curveToRelative(0f, 2.22f, 1.21f, 4.15f, 3f, 5.19f)
                lineToRelative(1f, -1.74f)
                curveToRelative(-1.19f, -0.7f, -2f, -1.97f, -2f, -3.45f)
                curveToRelative(0f, -0.65f, 0.17f, -1.25f, 0.44f, -1.79f)
                lineToRelative(1.58f, 1.58f)
                lineTo(10f, 12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                lineToRelative(0.21f, -0.02f)
                lineToRelative(0.01f, 0.01f)
                lineToRelative(7.51f, 7.51f)
                lineTo(21f, 20.23f)
                lineTo(4.27f, 3.5f)
                lineToRelative(-1f, -1f)
                close()
            }
        }.build()
        return _PortableWifiOff!!
    }

@Suppress("ObjectPropertyName")
private var _PortableWifiOff: ImageVector? = null
