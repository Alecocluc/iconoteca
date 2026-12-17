package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VpnKeyOff: ImageVector
    get() {
        if (_VpnKeyOff != null) {
            return _VpnKeyOff!!
        }
        _VpnKeyOff = ImageVector.Builder(
            name = "VpnKeyOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.98f, 6.81f)
                arcTo(6.012f, 6.012f, 0f, false, false, 1f, 12f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(2.21f, 0f, 4.15f, -1.2f, 5.18f, -2.99f)
                lineToRelative(6.89f, 6.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(1.88f, 1.89f)
                close()
                moveToRelative(5.01f, 5.01f)
                curveToRelative(0.01f, 0.06f, 0.01f, 0.12f, 0.01f, 0.18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                curveToRelative(0.06f, 0f, 0.12f, 0f, 0.18f, 0.01f)
                lineToRelative(1.81f, 1.81f)
                close()
                moveToRelative(11.33f, 5.68f)
                curveToRelative(0.42f, -0.37f, 0.68f, -0.91f, 0.68f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-8.17f)
                lineToRelative(7.49f, 7.5f)
            }
        }.build()
        return _VpnKeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKeyOff: ImageVector? = null
