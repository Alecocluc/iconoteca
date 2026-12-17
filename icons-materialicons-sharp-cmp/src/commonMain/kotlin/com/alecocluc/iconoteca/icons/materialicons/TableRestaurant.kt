package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TableRestaurant: ImageVector
    get() {
        if (_TableRestaurant != null) {
            return _TableRestaurant!!
        }
        _TableRestaurant = ImageVector.Builder(
            name = "TableRestaurant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.33f, 11f)
                lineToRelative(-2f, -7f)
                horizontalLineTo(3.67f)
                lineToRelative(-2f, 7f)
                horizontalLineTo(5.2f)
                lineTo(4f, 20f)
                horizontalLineToRelative(2f)
                lineToRelative(0.67f, -5f)
                horizontalLineToRelative(10.67f)
                lineToRelative(0.66f, 5f)
                horizontalLineToRelative(2f)
                lineToRelative(-1.2f, -9f)
                horizontalLineToRelative(3.53f)
                close()
                moveToRelative(-15.4f, 2f)
                lineToRelative(0.27f, -2f)
                horizontalLineToRelative(9.6f)
                lineToRelative(0.27f, 2f)
                horizontalLineTo(6.93f)
                close()
            }
        }.build()
        return _TableRestaurant!!
    }

@Suppress("ObjectPropertyName")
private var _TableRestaurant: ImageVector? = null
