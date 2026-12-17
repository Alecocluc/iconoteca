package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CarRental: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 15.01f)
                verticalLineTo(18f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.01f)
                close()
                moveToRelative(8f, 0.49f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(-6f, 0f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 9.6f)
                curveToRelative(-0.02f, -0.02f, -0.03f, -0.04f, -0.05f, -0.07f)
                curveToRelative(-0.38f, -0.52f, -0.92f, -0.53f, -0.92f, -0.53f)
                horizontalLineTo(7.72f)
                reflectiveCurveToRelative(-0.54f, 0.01f, -0.92f, 0.54f)
                curveToRelative(-0.02f, 0.02f, -0.03f, 0.04f, -0.05f, 0.06f)
                curveToRelative(-0.07f, 0.11f, -0.14f, 0.24f, -0.19f, 0.4f)
                curveToRelative(-0.22f, 0.66f, -0.74f, 2.22f, -1.56f, 4.69f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.45f, 0.35f, 0.81f, 0.78f, 0.81f)
                horizontalLineToRelative(0.44f)
                curveToRelative(0.43f, 0f, 0.78f, -0.36f, 0.78f, -0.81f)
                verticalLineTo(20f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.19f)
                curveToRelative(0f, 0.45f, 0.34f, 0.81f, 0.78f, 0.81f)
                horizontalLineToRelative(0.44f)
                curveToRelative(0.43f, 0f, 0.78f, -0.36f, 0.78f, -0.81f)
                verticalLineToRelative(-6.5f)
                curveToRelative(-0.82f, -2.46f, -1.34f, -4.03f, -1.56f, -4.69f)
                curveToRelative(-0.05f, -0.16f, -0.12f, -0.29f, -0.19f, -0.4f)
                close()
                moveTo(8.33f, 11f)
                horizontalLineToRelative(7.34f)
                lineToRelative(0.23f, 0.69f)
                lineToRelative(0.43f, 1.31f)
                horizontalLineTo(7.67f)
                lineToRelative(0.66f, -2f)
                close()
                moveTo(17f, 15.01f)
                verticalLineTo(18f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(0.01f)
                close()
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
            }
        }.build()
        return _CarRental!!
    }

@Suppress("ObjectPropertyName")
private var _CarRental: ImageVector? = null
