package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SignalCellularNoSim: ImageVector
    get() {
        if (_SignalCellularNoSim != null) {
            return _SignalCellularNoSim!!
        }
        _SignalCellularNoSim = ImageVector.Builder(
            name = "SignalCellularNoSim",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-6.17f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.21f, -1.42f, 0.59f)
                lineTo(7.95f, 5.06f)
                lineTo(19f, 16.11f)
                verticalLineTo(5f)
                close()
                moveTo(3.09f, 4.44f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(5f, 7.78f)
                verticalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(11.23f)
                lineToRelative(0.91f, 0.91f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(4.5f, 4.44f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _SignalCellularNoSim!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNoSim: ImageVector? = null
