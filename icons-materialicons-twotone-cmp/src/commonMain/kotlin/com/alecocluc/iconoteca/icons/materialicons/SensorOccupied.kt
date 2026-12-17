package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SensorOccupied: ImageVector
    get() {
        if (_SensorOccupied != null) {
            return _SensorOccupied!!
        }
        _SensorOccupied = ImageVector.Builder(
            name = "SensorOccupied",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.14f, 15f)
                horizontalLineToRelative(7.7f)
                curveToRelative(-1.16f, -0.65f, -2.5f, -1f, -3.85f, -1f)
                curveToRelative(-1.34f, 0f, -2.67f, 0.35f, -3.85f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(11f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-1.84f, 0f, -3.56f, 0.5f, -5.03f, 1.37f)
                curveToRelative(-0.61f, 0.35f, -0.97f, 1.02f, -0.97f, 1.72f)
                verticalLineTo(17f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1.91f)
                curveToRelative(0f, -0.7f, -0.36f, -1.36f, -0.97f, -1.72f)
                arcTo(9.844f, 9.844f, 0f, false, false, 12f, 12f)
                close()
                moveToRelative(-3.86f, 3f)
                curveToRelative(1.18f, -0.65f, 2.51f, -1f, 3.86f, -1f)
                reflectiveCurveToRelative(2.68f, 0.35f, 3.85f, 1f)
                horizontalLineTo(8.14f)
                close()
                moveToRelative(13.09f, -6.85f)
                lineToRelative(1.85f, -0.77f)
                arcTo(12.056f, 12.056f, 0f, false, false, 16.62f, 0.92f)
                lineToRelative(-0.77f, 1.85f)
                curveToRelative(2.42f, 1.02f, 4.36f, 2.96f, 5.38f, 5.38f)
                close()
                moveTo(8.15f, 2.77f)
                lineTo(7.38f, 0.92f)
                arcTo(12.089f, 12.089f, 0f, false, false, 0.92f, 7.38f)
                lineToRelative(1.85f, 0.77f)
                curveToRelative(1.02f, -2.42f, 2.96f, -4.36f, 5.38f, -5.38f)
                close()
                moveTo(2.77f, 15.85f)
                lineToRelative(-1.85f, 0.77f)
                curveToRelative(1.22f, 2.91f, 3.55f, 5.25f, 6.46f, 6.46f)
                lineToRelative(0.77f, -1.85f)
                arcToRelative(10.117f, 10.117f, 0f, false, true, -5.38f, -5.38f)
                close()
                moveToRelative(13.08f, 5.38f)
                lineToRelative(0.77f, 1.85f)
                curveToRelative(2.91f, -1.22f, 5.25f, -3.55f, 6.46f, -6.46f)
                lineToRelative(-1.85f, -0.77f)
                arcToRelative(10.117f, 10.117f, 0f, false, true, -5.38f, 5.38f)
                close()
            }
        }.build()
        return _SensorOccupied!!
    }

@Suppress("ObjectPropertyName")
private var _SensorOccupied: ImageVector? = null
