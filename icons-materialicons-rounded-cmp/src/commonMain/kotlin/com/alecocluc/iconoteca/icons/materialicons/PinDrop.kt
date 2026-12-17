package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PinDrop: ImageVector
    get() {
        if (_PinDrop != null) {
            return _PinDrop!!
        }
        _PinDrop = ImageVector.Builder(
            name = "PinDrop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 20f)
                horizontalLineToRelative(12f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(6f, -13f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, -5f)
                curveToRelative(3.27f, 0f, 7f, 2.46f, 7f, 7.15f)
                curveToRelative(0f, 2.98f, -2.13f, 6.12f, -6.39f, 9.39f)
                curveToRelative(-0.36f, 0.28f, -0.86f, 0.28f, -1.22f, 0f)
                curveTo(7.13f, 15.26f, 5f, 12.13f, 5f, 9.15f)
                curveTo(5f, 4.46f, 8.73f, 2f, 12f, 2f)
                close()
            }
        }.build()
        return _PinDrop!!
    }

@Suppress("ObjectPropertyName")
private var _PinDrop: ImageVector? = null
