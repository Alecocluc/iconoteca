package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HotelClass: ImageVector
    get() {
        if (_HotelClass != null) {
            return _HotelClass!!
        }
        _HotelClass = ImageVector.Builder(
            name = "HotelClass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(11f, 8.89f)
                lineToRelative(0.94f, 3.11f)
                horizontalLineToRelative(2.82f)
                lineToRelative(-2.27f, 1.62f)
                lineToRelative(0.93f, 3.01f)
                lineTo(11f, 14.79f)
                lineToRelative(-2.42f, 1.84f)
                lineToRelative(0.93f, -3.01f)
                lineTo(7.24f, 12f)
                horizontalLineToRelative(2.82f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 8.89f)
                lineToRelative(0.94f, 3.11f)
                horizontalLineToRelative(2.82f)
                lineToRelative(-2.27f, 1.62f)
                lineToRelative(0.93f, 3.01f)
                lineTo(11f, 14.79f)
                lineToRelative(-2.42f, 1.84f)
                lineToRelative(0.93f, -3.01f)
                lineTo(7.24f, 12f)
                horizontalLineToRelative(2.82f)
                lineTo(11f, 8.89f)
                close()
                moveTo(8.58f, 10f)
                horizontalLineTo(1f)
                lineToRelative(6.17f, 4.41f)
                lineTo(4.83f, 22f)
                lineTo(11f, 17.31f)
                lineTo(17.18f, 22f)
                lineToRelative(-2.35f, -7.59f)
                lineTo(21f, 10f)
                horizontalLineToRelative(-7.58f)
                lineTo(11f, 2f)
                lineToRelative(-2.42f, 8f)
                close()
                moveToRelative(12.78f, 12f)
                lineToRelative(-1.86f, -6.01f)
                lineTo(23.68f, 13f)
                horizontalLineToRelative(-3.44f)
                lineToRelative(-3.08f, 2.2f)
                lineToRelative(1.46f, 4.72f)
                lineTo(21.36f, 22f)
                close()
                moveTo(17f, 8f)
                lineToRelative(-1.82f, -6f)
                lineToRelative(-1.04f, 3.45f)
                lineToRelative(0.77f, 2.55f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _HotelClass!!
    }

@Suppress("ObjectPropertyName")
private var _HotelClass: ImageVector? = null
