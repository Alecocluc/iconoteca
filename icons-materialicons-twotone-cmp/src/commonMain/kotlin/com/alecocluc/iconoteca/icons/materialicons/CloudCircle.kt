package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CloudCircle: ImageVector
    get() {
        if (_CloudCircle != null) {
            return _CloudCircle!!
        }
        _CloudCircle = ImageVector.Builder(
            name = "CloudCircle",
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
                moveToRelative(4.08f, 12f)
                horizontalLineTo(8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.38f, -6.98f)
                arcToRelative(4.373f, 4.373f, 0f, false, true, 8.17f, 1.16f)
                curveToRelative(1.52f, 0.1f, 2.71f, 1.35f, 2.71f, 2.89f)
                curveToRelative(0f, 1.62f, -1.31f, 2.93f, -2.92f, 2.93f)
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
                moveToRelative(4.29f, -9.81f)
                arcToRelative(4.373f, 4.373f, 0f, false, false, -8.17f, -1.16f)
                arcTo(3.483f, 3.483f, 0f, false, false, 5f, 12.5f)
                curveTo(5f, 14.43f, 6.57f, 16f, 8.5f, 16f)
                horizontalLineToRelative(7.58f)
                curveToRelative(1.61f, 0f, 2.92f, -1.31f, 2.92f, -2.92f)
                curveToRelative(0f, -1.54f, -1.2f, -2.79f, -2.71f, -2.89f)
                close()
                moveTo(16f, 14f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(7.67f, 11f, 8.5f, 11f)
                horizontalLineToRelative(0.9f)
                lineToRelative(0.49f, -1.05f)
                arcToRelative(2.377f, 2.377f, 0f, false, true, 4.44f, 0.63f)
                lineToRelative(0.28f, 1.42f)
                horizontalLineTo(16f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _CloudCircle!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCircle: ImageVector? = null
