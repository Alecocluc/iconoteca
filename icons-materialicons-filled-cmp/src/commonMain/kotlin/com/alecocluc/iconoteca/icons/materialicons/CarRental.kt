package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.CarRental: ImageVector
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
                moveTo(16.39f, 9f)
                horizontalLineTo(7.61f)
                curveToRelative(-0.43f, 0f, -0.81f, 0.28f, -0.95f, 0.68f)
                lineToRelative(-1.66f, 5f)
                verticalLineToRelative(6.81f)
                curveToRelative(0f, 0.29f, 0.23f, 0.51f, 0.5f, 0.51f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-6.81f)
                lineToRelative(-1.66f, -5f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -0.95f, -0.69f)
                close()
                moveToRelative(-8.61f, 9f)
                curveToRelative(-0.68f, 0f, -1.22f, -0.54f, -1.22f, -1.22f)
                reflectiveCurveToRelative(0.54f, -1.22f, 1.22f, -1.22f)
                reflectiveCurveTo(9f, 16.11f, 9f, 16.78f)
                reflectiveCurveTo(8.46f, 18f, 7.78f, 18f)
                close()
                moveToRelative(8.44f, 0f)
                curveToRelative(-0.67f, 0f, -1.22f, -0.54f, -1.22f, -1.22f)
                reflectiveCurveToRelative(0.54f, -1.22f, 1.22f, -1.22f)
                reflectiveCurveToRelative(1.22f, 0.54f, 1.22f, 1.22f)
                reflectiveCurveTo(16.9f, 18f, 16.22f, 18f)
                close()
                moveToRelative(-9.93f, -4f)
                lineToRelative(1.33f, -4f)
                horizontalLineToRelative(8.78f)
                lineToRelative(1.33f, 4f)
                horizontalLineTo(6.29f)
                close()
                moveToRelative(4.54f, -11f)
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
            }
        }.build()
        return _CarRental!!
    }

@Suppress("ObjectPropertyName")
private var _CarRental: ImageVector? = null
