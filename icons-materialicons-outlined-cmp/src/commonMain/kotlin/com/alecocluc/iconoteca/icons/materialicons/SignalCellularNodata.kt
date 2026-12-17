package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellularNodata: ImageVector
    get() {
        if (_SignalCellularNodata != null) {
            return _SignalCellularNodata!!
        }
        _SignalCellularNodata = ImageVector.Builder(
            name = "SignalCellularNodata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 13f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(9f)
                horizontalLineTo(2f)
                lineTo(22f, 2f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(-1f, 2.41f)
                lineTo(19.59f, 14f)
                lineToRelative(-2.09f, 2.09f)
                lineTo(15.41f, 14f)
                lineTo(14f, 15.41f)
                lineToRelative(2.09f, 2.09f)
                lineTo(14f, 19.59f)
                lineTo(15.41f, 21f)
                lineToRelative(2.09f, -2.08f)
                lineTo(19.59f, 21f)
                lineTo(21f, 19.59f)
                lineToRelative(-2.08f, -2.09f)
                lineTo(21f, 15.41f)
                close()
            }
        }.build()
        return _SignalCellularNodata!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNodata: ImageVector? = null
