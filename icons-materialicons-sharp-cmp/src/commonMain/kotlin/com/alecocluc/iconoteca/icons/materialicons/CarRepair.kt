package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CarRepair: ImageVector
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
                moveTo(4f, 17.01f)
                verticalLineTo(19f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-1.99f)
                horizontalLineTo(4f)
                close()
                moveTo(7f, 14f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.69f)
                lineTo(17.11f, 3f)
                horizontalLineTo(6.89f)
                lineTo(5f, 8.69f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(2f, -2.5f)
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
                lineToRelative(0.66f, 2f)
                horizontalLineTo(7.67f)
                lineToRelative(0.66f, -2f)
                close()
            }
        }.build()
        return _CarRepair!!
    }

@Suppress("ObjectPropertyName")
private var _CarRepair: ImageVector? = null
