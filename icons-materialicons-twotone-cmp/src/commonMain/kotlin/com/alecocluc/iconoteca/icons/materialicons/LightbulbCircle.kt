package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LightbulbCircle: ImageVector
    get() {
        if (_LightbulbCircle != null) {
            return _LightbulbCircle!!
        }
        _LightbulbCircle = ImageVector.Builder(
            name = "LightbulbCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.41f, 0f, -8f, 3.59f, -8f, 8f)
                reflectiveCurveToRelative(3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                close()
                moveToRelative(0f, 15f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(3f, -2.5f)
                horizontalLineTo(9f)
                verticalLineTo(15f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-0.03f, -2.5f)
                horizontalLineTo(9.03f)
                arcTo(4.966f, 4.966f, 0f, false, true, 7f, 10f)
                curveToRelative(0f, -2.76f, 2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 1.64f, -0.8f, 3.09f, -2.03f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 19f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(-3f, -4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(3f, -10f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                curveToRelative(0f, 1.64f, 0.8f, 3.09f, 2.03f, 4f)
                horizontalLineToRelative(5.95f)
                arcTo(4.985f, 4.985f, 0f, false, false, 17f, 10f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(2.43f, 7.5f)
                horizontalLineTo(9.57f)
                arcTo(3.473f, 3.473f, 0f, false, true, 8.5f, 10f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                curveToRelative(0f, 0.95f, -0.39f, 1.84f, -1.07f, 2.5f)
                close()
            }
        }.build()
        return _LightbulbCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCircle: ImageVector? = null
