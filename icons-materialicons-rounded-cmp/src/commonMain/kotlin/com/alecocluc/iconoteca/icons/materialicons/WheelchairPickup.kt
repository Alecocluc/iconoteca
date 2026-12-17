package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WheelchairPickup: ImageVector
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
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.5f)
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
                moveToRelative(2.5f, -3f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4.46f)
                lineToRelative(1.92f, 2.88f)
                curveToRelative(0.31f, 0.46f, 0.93f, 0.58f, 1.39f, 0.28f)
                curveToRelative(0.46f, -0.31f, 0.58f, -0.93f, 0.28f, -1.39f)
                lineToRelative(-2.21f, -3.32f)
                curveToRelative(-0.19f, -0.28f, -0.51f, -0.45f, -0.84f, -0.45f)
                close()
            }
        }.build()
        return _WheelchairPickup!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairPickup: ImageVector? = null
