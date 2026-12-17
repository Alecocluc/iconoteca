package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ThermostatAuto: ImageVector
    get() {
        if (_ThermostatAuto != null) {
            return _ThermostatAuto!!
        }
        _ThermostatAuto = ImageVector.Builder(
            name = "ThermostatAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.8f, 13.6f)
                lineTo(9f, 13f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(7f)
                lineToRelative(-0.8f, 0.6f)
                curveTo(5.45f, 14.16f, 5f, 15.06f, 5f, 16f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -0.94f, -0.45f, -1.83f, -1.2f, -2.4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 12f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                reflectiveCurveTo(5f, 4.34f, 5f, 6f)
                verticalLineToRelative(6f)
                curveToRelative(-1.21f, 0.91f, -2f, 2.37f, -2f, 4f)
                curveToRelative(0f, 1.12f, 0.38f, 2.14f, 1f, 2.97f)
                verticalLineTo(19f)
                horizontalLineToRelative(0.02f)
                curveToRelative(0.91f, 1.21f, 2.35f, 2f, 3.98f, 2f)
                reflectiveCurveToRelative(3.06f, -0.79f, 3.98f, -2f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.03f)
                curveToRelative(0.62f, -0.83f, 1f, -1.85f, 1f, -2.97f)
                curveToRelative(0f, -1.63f, -0.79f, -3.09f, -2f, -4f)
                close()
                moveToRelative(-6f, 4f)
                curveToRelative(0f, -0.94f, 0.45f, -1.84f, 1.2f, -2.4f)
                lineTo(7f, 13f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(7f)
                lineToRelative(0.8f, 0.6f)
                curveToRelative(0.75f, 0.57f, 1.2f, 1.46f, 1.2f, 2.4f)
                horizontalLineTo(5f)
                close()
                moveTo(18.62f, 4f)
                horizontalLineToRelative(-1.61f)
                lineToRelative(-3.38f, 9f)
                horizontalLineToRelative(1.56f)
                lineToRelative(0.81f, -2.3f)
                horizontalLineToRelative(3.63f)
                lineToRelative(0.8f, 2.3f)
                horizontalLineTo(22f)
                lineToRelative(-3.38f, -9f)
                close()
                moveToRelative(-2.15f, 5.39f)
                lineToRelative(1.31f, -3.72f)
                horizontalLineToRelative(0.08f)
                lineToRelative(1.31f, 3.72f)
                horizontalLineToRelative(-2.7f)
                close()
            }
        }.build()
        return _ThermostatAuto!!
    }

@Suppress("ObjectPropertyName")
private var _ThermostatAuto: ImageVector? = null
