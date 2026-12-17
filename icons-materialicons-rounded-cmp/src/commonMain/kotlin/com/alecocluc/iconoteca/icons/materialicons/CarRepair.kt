package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CarRepair: ImageVector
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
            ) {
                moveTo(7f, 15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(8.69f)
                lineTo(17.44f, 4f)
                curveToRelative(-0.05f, -0.16f, -0.12f, -0.29f, -0.19f, -0.4f)
                curveToRelative(-0.02f, -0.02f, -0.03f, -0.04f, -0.05f, -0.07f)
                curveToRelative(-0.38f, -0.52f, -0.92f, -0.53f, -0.92f, -0.53f)
                horizontalLineTo(7.72f)
                reflectiveCurveToRelative(-0.54f, 0.01f, -0.92f, 0.54f)
                curveToRelative(-0.02f, 0.02f, -0.03f, 0.04f, -0.05f, 0.06f)
                curveToRelative(-0.07f, 0.11f, -0.14f, 0.24f, -0.19f, 0.4f)
                lineTo(5f, 8.69f)
                verticalLineTo(15f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(2f, -3.5f)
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
                moveTo(8.33f, 5f)
                horizontalLineToRelative(7.34f)
                lineToRelative(0.23f, 0.69f)
                lineToRelative(0.43f, 1.31f)
                horizontalLineTo(7.67f)
                lineToRelative(0.66f, -2f)
                close()
                moveTo(4f, 18.01f)
                curveToRelative(0f, 0.54f, 0.45f, 0.99f, 0.99f, 0.99f)
                horizontalLineTo(11f)
                verticalLineToRelative(2.01f)
                curveToRelative(0f, 0.55f, 0.45f, 0.99f, 0.99f, 0.99f)
                horizontalLineTo(12f)
                curveToRelative(0.55f, 0f, 0.99f, -0.45f, 0.99f, -0.99f)
                verticalLineTo(19f)
                horizontalLineTo(19f)
                curveToRelative(0.55f, 0f, 0.99f, -0.45f, 0.99f, -0.99f)
                curveToRelative(0f, -0.55f, -0.45f, -0.99f, -0.99f, -0.99f)
                horizontalLineTo(4.99f)
                arcToRelative(0.986f, 0.986f, 0f, false, false, -0.99f, 0.99f)
                close()
            }
        }.build()
        return _CarRepair!!
    }

@Suppress("ObjectPropertyName")
private var _CarRepair: ImageVector? = null
