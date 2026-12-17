package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellularConnectedNoInternet4Bar: ImageVector
    get() {
        if (_SignalCellularConnectedNoInternet4Bar != null) {
            return _SignalCellularConnectedNoInternet4Bar!!
        }
        _SignalCellularConnectedNoInternet4Bar = ImageVector.Builder(
            name = "SignalCellularConnectedNoInternet4Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 18f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveTo(2f, 22f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                lineTo(2f, 22f)
                close()
            }
        }.build()
        return _SignalCellularConnectedNoInternet4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularConnectedNoInternet4Bar: ImageVector? = null
