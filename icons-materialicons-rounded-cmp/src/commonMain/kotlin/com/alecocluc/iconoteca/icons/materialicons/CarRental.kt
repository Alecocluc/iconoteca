package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CarRental: ImageVector
    get() {
        if (_CarRental != null) {
            return _CarRental!!
        }
        _CarRental = ImageVector.Builder(
            name = "CarRental",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                curveToRelative(1.3f, 0f, 2.41f, -0.84f, 2.83f, -2f)
                horizontalLineTo(16f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-7.17f)
                arcTo(3.004f, 3.004f, 0f, false, false, 7.4f, 1.06f)
                curveToRelative(-1.17f, 0.23f, -2.12f, 1.19f, -2.35f, 2.36f)
                curveTo(4.7f, 5.32f, 6.15f, 7f, 8f, 7f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(8.39f, 6f)
                horizontalLineTo(7.61f)
                curveToRelative(-0.43f, 0f, -0.81f, 0.28f, -0.95f, 0.68f)
                lineTo(5f, 14.69f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6.31f)
                lineToRelative(-1.66f, -5.01f)
                curveToRelative(-0.14f, -0.4f, -0.52f, -0.68f, -0.95f, -0.68f)
                close()
                moveTo(9f, 17.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveTo(7.67f, 13f)
                lineToRelative(0.66f, -2f)
                horizontalLineToRelative(7.34f)
                lineToRelative(0.66f, 2f)
                horizontalLineTo(7.67f)
                close()
            }
        }.build()
        return _CarRental!!
    }

@Suppress("ObjectPropertyName")
private var _CarRental: ImageVector? = null
