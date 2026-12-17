package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FireTruck: ImageVector
    get() {
        if (_FireTruck != null) {
            return _FireTruck!!
        }
        _FireTruck = ImageVector.Builder(
            name = "FireTruck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 16f)
                horizontalLineToRelative(1.78f)
                curveToRelative(0.55f, -0.61f, 1.34f, -1f, 2.22f, -1f)
                reflectiveCurveToRelative(1.67f, 0.39f, 2.22f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(-3f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(11f, 0f)
                horizontalLineToRelative(0.78f)
                curveToRelative(0.55f, -0.61f, 1.34f, -1f, 2.22f, -1f)
                reflectiveCurveToRelative(1.67f, 0.39f, 2.22f, 1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.9f, 10.69f)
                lineToRelative(-1.44f, -4.32f)
                arcTo(2.01f, 2.01f, 0f, false, false, 19.56f, 5f)
                horizontalLineTo(19f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineTo(1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(4f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6.68f)
                curveToRelative(0f, -0.21f, -0.03f, -0.42f, -0.1f, -0.63f)
                close()
                moveTo(7f, 19f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(5f, -3f)
                horizontalLineTo(9.22f)
                curveToRelative(-0.55f, -0.61f, -1.33f, -1f, -2.22f, -1f)
                reflectiveCurveToRelative(-1.67f, 0.39f, -2.22f, 1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(2f, -9f)
                horizontalLineToRelative(5.56f)
                lineToRelative(1.33f, 4f)
                horizontalLineTo(14f)
                verticalLineTo(7f)
                close()
                moveToRelative(3f, 12f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(4f, -3f)
                horizontalLineToRelative(-1.78f)
                curveToRelative(-0.55f, -0.61f, -1.34f, -1f, -2.22f, -1f)
                reflectiveCurveToRelative(-1.67f, 0.39f, -2.22f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                horizontalLineTo(1f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                verticalLineTo(10f)
                horizontalLineToRelative(10f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(-5.75f, 0f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3.25f, 0f)
                horizontalLineTo(6.75f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _FireTruck!!
    }

@Suppress("ObjectPropertyName")
private var _FireTruck: ImageVector? = null
