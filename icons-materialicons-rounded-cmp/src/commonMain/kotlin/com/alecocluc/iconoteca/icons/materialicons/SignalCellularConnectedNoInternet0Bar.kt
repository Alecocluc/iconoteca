package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SignalCellularConnectedNoInternet0Bar: ImageVector
    get() {
        if (_SignalCellularConnectedNoInternet0Bar != null) {
            return _SignalCellularConnectedNoInternet0Bar!!
        }
        _SignalCellularConnectedNoInternet0Bar = ImageVector.Builder(
            name = "SignalCellularConnectedNoInternet0Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 18f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(-3f, -2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                lineTo(22f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6.83f)
                lineTo(6.83f, 20f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _SignalCellularConnectedNoInternet0Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularConnectedNoInternet0Bar: ImageVector? = null
