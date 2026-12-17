package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ThermostatAuto: ImageVector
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
                moveTo(17.81f, 4f)
                curveToRelative(-0.48f, 0f, -0.92f, 0.3f, -1.09f, 0.75f)
                lineTo(14f, 12.02f)
                curveToRelative(-0.18f, 0.47f, 0.17f, 0.98f, 0.67f, 0.98f)
                curveToRelative(0.31f, 0f, 0.58f, -0.19f, 0.68f, -0.48f)
                lineTo(16f, 10.7f)
                horizontalLineToRelative(3.63f)
                lineToRelative(0.64f, 1.82f)
                arcToRelative(0.725f, 0.725f, 0f, true, false, 1.36f, -0.5f)
                lineTo(18.9f, 4.75f)
                curveToRelative(-0.17f, -0.45f, -0.6f, -0.75f, -1.09f, -0.75f)
                close()
                moveToRelative(-1.34f, 5.39f)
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
