package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SportsBaseball: ImageVector
    get() {
        if (_SportsBaseball != null) {
            return _SportsBaseball!!
        }
        _SportsBaseball = ImageVector.Builder(
            name = "SportsBaseball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5.61f, 7.22f)
                curveTo(4.6f, 8.55f, 4f, 10.2f, 4f, 12f)
                reflectiveCurveToRelative(0.6f, 3.45f, 1.61f, 4.78f)
                arcToRelative(5.975f, 5.975f, 0f, false, false, 0f, -9.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 12f)
                curveToRelative(0f, -2.52f, 1.17f, -4.77f, 3f, -6.24f)
                curveTo(15.63f, 4.66f, 13.89f, 4f, 12f, 4f)
                reflectiveCurveToRelative(-3.63f, 0.66f, -5f, 1.76f)
                curveToRelative(1.83f, 1.47f, 3f, 3.71f, 3f, 6.24f)
                reflectiveCurveToRelative(-1.17f, 4.77f, -3f, 6.24f)
                curveToRelative(1.37f, 1.1f, 3.11f, 1.76f, 5f, 1.76f)
                reflectiveCurveToRelative(3.63f, -0.66f, 5f, -1.76f)
                curveToRelative(-1.83f, -1.47f, -3f, -3.72f, -3f, -6.24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18.39f, 7.22f)
                arcToRelative(5.975f, 5.975f, 0f, false, false, 0f, 9.56f)
                curveTo(19.4f, 15.45f, 20f, 13.8f, 20f, 12f)
                reflectiveCurveToRelative(-0.6f, -3.45f, -1.61f, -4.78f)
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
                moveTo(5.61f, 16.78f)
                curveTo(4.6f, 15.45f, 4f, 13.8f, 4f, 12f)
                reflectiveCurveToRelative(0.6f, -3.45f, 1.61f, -4.78f)
                arcToRelative(5.975f, 5.975f, 0f, false, true, 0f, 9.56f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-1.89f, 0f, -3.63f, -0.66f, -5f, -1.76f)
                curveToRelative(1.83f, -1.47f, 3f, -3.71f, 3f, -6.24f)
                reflectiveCurveTo(8.83f, 7.23f, 7f, 5.76f)
                curveTo(8.37f, 4.66f, 10.11f, 4f, 12f, 4f)
                reflectiveCurveToRelative(3.63f, 0.66f, 5f, 1.76f)
                curveToRelative(-1.83f, 1.47f, -3f, 3.71f, -3f, 6.24f)
                reflectiveCurveToRelative(1.17f, 4.77f, 3f, 6.24f)
                arcTo(7.963f, 7.963f, 0f, false, true, 12f, 20f)
                close()
                moveToRelative(6.39f, -3.22f)
                arcToRelative(5.975f, 5.975f, 0f, false, true, 0f, -9.56f)
                curveTo(19.4f, 8.55f, 20f, 10.2f, 20f, 12f)
                reflectiveCurveToRelative(-0.6f, 3.45f, -1.61f, 4.78f)
                close()
            }
        }.build()
        return _SportsBaseball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsBaseball: ImageVector? = null
