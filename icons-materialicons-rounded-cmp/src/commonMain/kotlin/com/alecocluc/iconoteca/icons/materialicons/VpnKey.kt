package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VpnKey: ImageVector
    get() {
        if (_VpnKey != null) {
            return _VpnKey!!
        }
        _VpnKey = ImageVector.Builder(
            name = "VpnKey",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.65f, 10f)
                arcToRelative(5.998f, 5.998f, 0f, false, false, -6.88f, -3.88f)
                curveToRelative(-2.29f, 0.46f, -4.15f, 2.29f, -4.63f, 4.58f)
                arcTo(6.006f, 6.006f, 0f, false, false, 7f, 18f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 5.65f, -4f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-8.35f)
                close()
                moveTo(7f, 14f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _VpnKey!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKey: ImageVector? = null
