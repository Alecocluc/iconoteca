package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CarRental: ImageVector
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
                moveTo(10.83f, 3f)
                arcTo(3.01f, 3.01f, 0f, false, false, 8f, 1f)
                curveTo(6.34f, 1f, 5f, 2.34f, 5f, 4f)
                curveToRelative(0f, 1.65f, 1.34f, 3f, 3f, 3f)
                curveToRelative(1.3f, 0f, 2.41f, -0.84f, 2.83f, -2f)
                horizontalLineTo(16f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                horizontalLineToRelative(-8.17f)
                close()
                moveTo(8f, 5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(9.11f, 4f)
                horizontalLineTo(6.89f)
                lineTo(5f, 14.69f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7.31f)
                lineTo(17.11f, 9f)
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
