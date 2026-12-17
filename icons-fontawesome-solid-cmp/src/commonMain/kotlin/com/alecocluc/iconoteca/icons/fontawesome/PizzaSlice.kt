package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PizzaSlice: ImageVector
    get() {
        if (_PizzaSlice != null) {
            return _PizzaSlice!!
        }
        _PizzaSlice = ImageVector.Builder(
            name = "PizzaSlice",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.7f, 0.9f)
                curveToRelative(-22.8f, -1.6f, -41.9f, 14f, -47.5f, 34.7f)
                lineTo(112.5f, 72f)
                curveTo(293.3f, 72.3f, 439.7f, 218.7f, 440f, 399.5f)
                lineToRelative(36.4f, -9.7f)
                curveToRelative(20.8f, -5.5f, 36.3f, -24.7f, 34.7f, -47.5f)
                curveToRelative(-12.6f, -182.8f, -158.6f, -328.8f, -341.4f, -341.4f)
                close()
                moveToRelative(222f, 411.5f)
                curveToRelative(0.2f, -4.1f, 0.3f, -8.2f, 0.3f, -12.4f)
                curveToRelative(0f, -154.6f, -125.4f, -280f, -280f, -280f)
                curveToRelative(-4.1f, 0f, -8.3f, 0.1f, -12.4f, 0.3f)
                lineTo(0.5f, 491.9f)
                curveToRelative(-1.5f, 5.5f, 0.1f, 11.4f, 4.1f, 15.4f)
                reflectiveCurveToRelative(9.9f, 5.6f, 15.4f, 4.1f)
                lineToRelative(371.6f, -99.1f)
                close()
                moveTo(176f, 208f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(64f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(96f, 384f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _PizzaSlice!!
    }

@Suppress("ObjectPropertyName")
private var _PizzaSlice: ImageVector? = null
