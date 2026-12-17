package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.VpnKeyOff: ImageVector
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
                moveTo(20.83f, 18f)
                horizontalLineTo(21f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineTo(12.83f)
                lineToRelative(8f, 8f)
                close()
                moveToRelative(-1.05f, 4.61f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(2.59f, 2.59f)
                arcTo(6.012f, 6.012f, 0f, false, false, 1f, 12f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(2.21f, 0f, 4.15f, -1.2f, 5.18f, -2.99f)
                lineToRelative(7.6f, 7.6f)
                close()
                moveTo(8.99f, 11.82f)
                curveToRelative(0.01f, 0.06f, 0.01f, 0.12f, 0.01f, 0.18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                curveToRelative(0.06f, 0f, 0.12f, 0f, 0.18f, 0.01f)
                lineToRelative(1.81f, 1.81f)
                close()
            }
        }.build()
        return _VpnKeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKeyOff: ImageVector? = null
