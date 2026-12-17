package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CarRepair: ImageVector
    get() {
        if (_CarRepair != null) {
            return _CarRepair!!
        }
        _CarRepair = ImageVector.Builder(
            name = "CarRepair",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 9.01f)
                verticalLineTo(9f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                verticalLineTo(9.01f)
                close()
                moveTo(9f, 11.5f)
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
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 10.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 10.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.78f, 16f)
                horizontalLineToRelative(0.44f)
                curveToRelative(0.43f, 0f, 0.78f, -0.36f, 0.78f, -0.81f)
                verticalLineTo(14f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.19f)
                curveToRelative(0f, 0.45f, 0.34f, 0.81f, 0.78f, 0.81f)
                horizontalLineToRelative(0.44f)
                curveToRelative(0.43f, 0f, 0.78f, -0.36f, 0.78f, -0.81f)
                verticalLineToRelative(-6.5f)
                lineTo(17.44f, 4f)
                curveToRelative(-0.05f, -0.16f, -0.12f, -0.29f, -0.19f, -0.4f)
                curveToRelative(-0.02f, -0.02f, -0.03f, -0.04f, -0.05f, -0.07f)
                curveToRelative(-0.38f, -0.52f, -0.92f, -0.53f, -0.92f, -0.53f)
                horizontalLineTo(7.72f)
                reflectiveCurveToRelative(-0.54f, 0.01f, -0.92f, 0.54f)
                curveToRelative(-0.02f, 0.02f, -0.03f, 0.04f, -0.05f, 0.06f)
                curveToRelative(-0.07f, 0.11f, -0.14f, 0.24f, -0.19f, 0.4f)
                lineTo(5f, 8.69f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.45f, 0.35f, 0.81f, 0.78f, 0.81f)
                close()
                moveTo(8.33f, 5f)
                horizontalLineToRelative(7.34f)
                lineToRelative(0.23f, 0.69f)
                lineToRelative(0.43f, 1.31f)
                horizontalLineTo(7.67f)
                lineToRelative(0.66f, -2f)
                close()
                moveTo(7f, 9.01f)
                verticalLineTo(9f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineTo(9.01f)
                close()
                moveToRelative(-3f, 8f)
                verticalLineTo(19f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-1.99f)
                close()
            }
        }.build()
        return _CarRepair!!
    }

@Suppress("ObjectPropertyName")
private var _CarRepair: ImageVector? = null
