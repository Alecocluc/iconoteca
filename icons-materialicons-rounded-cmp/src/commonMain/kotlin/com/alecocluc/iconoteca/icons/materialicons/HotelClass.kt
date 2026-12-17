package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HotelClass: ImageVector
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
            ) {
                moveTo(8.58f, 10f)
                horizontalLineTo(2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.29f, 0.91f)
                lineToRelative(4.91f, 3.51f)
                lineToRelative(-1.89f, 6.1f)
                curveToRelative(-0.14f, 0.46f, 0.39f, 0.84f, 0.78f, 0.55f)
                lineTo(11f, 17.31f)
                lineToRelative(4.93f, 3.75f)
                curveToRelative(0.39f, 0.29f, 0.92f, -0.08f, 0.78f, -0.55f)
                lineToRelative(-1.89f, -6.1f)
                lineToRelative(4.91f, -3.51f)
                curveToRelative(0.4f, -0.28f, 0.2f, -0.91f, -0.29f, -0.91f)
                horizontalLineToRelative(-6.02f)
                lineToRelative(-1.95f, -6.42f)
                curveToRelative(-0.14f, -0.47f, -0.81f, -0.47f, -0.96f, 0f)
                lineTo(8.58f, 10f)
                close()
                moveTo(20.9f, 20.51f)
                lineToRelative(-1.4f, -4.52f)
                lineToRelative(2.91f, -2.08f)
                curveToRelative(0.4f, -0.28f, 0.2f, -0.91f, -0.29f, -0.91f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(-3.08f, 2.2f)
                lineToRelative(1.46f, 4.72f)
                lineToRelative(1.5f, 1.14f)
                curveToRelative(0.39f, 0.29f, 0.92f, -0.09f, 0.78f, -0.55f)
                close()
                moveTo(17f, 8f)
                lineToRelative(-1.34f, -4.42f)
                curveToRelative(-0.14f, -0.47f, -0.81f, -0.47f, -0.96f, 0f)
                lineToRelative(-0.57f, 1.87f)
                lineToRelative(0.78f, 2.55f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _HotelClass!!
    }

@Suppress("ObjectPropertyName")
private var _HotelClass: ImageVector? = null
