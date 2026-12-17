package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WheelchairPickup: ImageVector
    get() {
        if (_WheelchairPickup != null) {
            return _WheelchairPickup!!
        }
        _WheelchairPickup = ImageVector.Builder(
            name = "WheelchairPickup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 4f)
                curveToRelative(0f, -1.11f, 0.89f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.89f, 2f, 2f)
                reflectiveCurveToRelative(-0.89f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.89f, -2f, -2f)
                close()
                moveToRelative(5.5f, 6.95f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-0.11f)
                curveToRelative(-1.24f, -1.26f, -2f, -2.99f, -2f, -4.89f)
                curveToRelative(0f, -2.58f, 1.41f, -4.84f, 3.5f, -6.05f)
                close()
                moveTo(16.5f, 17f)
                curveToRelative(0f, 1.65f, -1.35f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.35f, -3f, -3f)
                curveToRelative(0f, -1.11f, 0.61f, -2.06f, 1.5f, -2.58f)
                verticalLineToRelative(-2.16f)
                curveToRelative(-2.02f, 0.64f, -3.5f, 2.51f, -3.5f, 4.74f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3.04f, -3f)
                horizontalLineTo(15f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(5.46f)
                lineToRelative(2.47f, 3.71f)
                lineToRelative(1.66f, -1.11f)
                lineToRelative(-3.05f, -4.6f)
                close()
            }
        }.build()
        return _WheelchairPickup!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairPickup: ImageVector? = null
