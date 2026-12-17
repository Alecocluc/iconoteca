package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RemoveRedEye: ImageVector
    get() {
        if (_RemoveRedEye != null) {
            return _RemoveRedEye!!
        }
        _RemoveRedEye = ImageVector.Builder(
            name = "RemoveRedEye",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 6.5f)
                arcTo(9.77f, 9.77f, 0f, false, false, 3.18f, 12f)
                curveToRelative(1.65f, 3.37f, 5.02f, 5.5f, 8.82f, 5.5f)
                reflectiveCurveToRelative(7.17f, -2.13f, 8.82f, -5.5f)
                arcTo(9.77f, 9.77f, 0f, false, false, 12f, 6.5f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(-2.48f, 0f, -4.5f, -2.02f, -4.5f, -4.5f)
                reflectiveCurveTo(9.52f, 7.5f, 12f, 7.5f)
                reflectiveCurveToRelative(4.5f, 2.02f, 4.5f, 4.5f)
                reflectiveCurveToRelative(-2.02f, 4.5f, -4.5f, 4.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                curveTo(7f, 4.5f, 2.73f, 7.61f, 1f, 12f)
                curveToRelative(1.73f, 4.39f, 6f, 7.5f, 11f, 7.5f)
                reflectiveCurveToRelative(9.27f, -3.11f, 11f, -7.5f)
                curveToRelative(-1.73f, -4.39f, -6f, -7.5f, -11f, -7.5f)
                close()
                moveToRelative(0f, 13f)
                arcTo(9.77f, 9.77f, 0f, false, true, 3.18f, 12f)
                curveTo(4.83f, 8.63f, 8.21f, 6.5f, 12f, 6.5f)
                reflectiveCurveToRelative(7.17f, 2.13f, 8.82f, 5.5f)
                arcTo(9.77f, 9.77f, 0f, false, true, 12f, 17.5f)
                close()
                moveToRelative(0f, -10f)
                curveToRelative(-2.48f, 0f, -4.5f, 2.02f, -4.5f, 4.5f)
                reflectiveCurveToRelative(2.02f, 4.5f, 4.5f, 4.5f)
                reflectiveCurveToRelative(4.5f, -2.02f, 4.5f, -4.5f)
                reflectiveCurveToRelative(-2.02f, -4.5f, -4.5f, -4.5f)
                close()
                moveToRelative(0f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _RemoveRedEye!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveRedEye: ImageVector? = null
