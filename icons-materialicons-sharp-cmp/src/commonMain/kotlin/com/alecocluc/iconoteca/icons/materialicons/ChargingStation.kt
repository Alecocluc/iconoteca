package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ChargingStation: ImageVector
    get() {
        if (_ChargingStation != null) {
            return _ChargingStation!!
        }
        _ChargingStation = ImageVector.Builder(
            name = "ChargingStation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.5f, 11f)
                lineToRelative(-3f, 6f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                lineToRelative(3f, -6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                close()
                moveTo(5f, 1f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(22f)
                horizontalLineTo(5f)
                verticalLineTo(1f)
                close()
                moveToRelative(2f, 5f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(10f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ChargingStation!!
    }

@Suppress("ObjectPropertyName")
private var _ChargingStation: ImageVector? = null
