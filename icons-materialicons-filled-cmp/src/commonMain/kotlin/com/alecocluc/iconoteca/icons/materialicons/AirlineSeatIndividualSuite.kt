package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AirlineSeatIndividualSuite: ImageVector
    get() {
        if (_AirlineSeatIndividualSuite != null) {
            return _AirlineSeatIndividualSuite!!
        }
        _AirlineSeatIndividualSuite = ImageVector.Builder(
            name = "AirlineSeatIndividualSuite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 13f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                reflectiveCurveTo(8.65f, 7f, 7f, 7f)
                reflectiveCurveToRelative(-3f, 1.35f, -3f, 3f)
                reflectiveCurveToRelative(1.35f, 3f, 3f, 3f)
                close()
                moveToRelative(12f, -6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(7f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineTo(1f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
            }
        }.build()
        return _AirlineSeatIndividualSuite!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatIndividualSuite: ImageVector? = null
