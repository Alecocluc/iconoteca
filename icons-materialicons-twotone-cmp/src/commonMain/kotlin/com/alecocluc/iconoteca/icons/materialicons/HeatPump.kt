package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HeatPump: ImageVector
    get() {
        if (_HeatPump != null) {
            return _HeatPump!!
        }
        _HeatPump = ImageVector.Builder(
            name = "HeatPump",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 19f)
                horizontalLineToRelative(14f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(7f, -13f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                close()
                moveToRelative(-0.75f, -2.08f)
                curveToRelative(-0.55f, -0.1f, -1.05f, -0.32f, -1.5f, -0.62f)
                lineToRelative(1.5f, -1.5f)
                verticalLineToRelative(2.12f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineToRelative(-2.11f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(-0.45f, 0.3f, -0.95f, 0.51f, -1.5f, 0.61f)
                close()
                moveToRelative(2.56f, -1.67f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(2.11f)
                curveToRelative(-0.1f, 0.55f, -0.31f, 1.05f, -0.61f, 1.5f)
                close()
                moveToRelative(0.61f, -3f)
                horizontalLineToRelative(-2.11f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, 0.45f, 0.51f, 0.95f, 0.61f, 1.5f)
                close()
                moveToRelative(-3.17f, -3.17f)
                curveToRelative(0.55f, 0.1f, 1.05f, 0.32f, 1.5f, 0.62f)
                lineToRelative(-1.5f, 1.5f)
                verticalLineTo(8.08f)
                close()
                moveTo(12f, 11f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(-0.75f, -2.92f)
                verticalLineToRelative(2.11f)
                lineToRelative(-1.5f, -1.5f)
                curveToRelative(0.45f, -0.3f, 0.95f, -0.51f, 1.5f, -0.61f)
                close()
                moveTo(8.69f, 9.75f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineTo(8.08f)
                curveToRelative(0.1f, -0.55f, 0.31f, -1.05f, 0.61f, -1.5f)
                close()
                moveToRelative(1.5f, 3f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.3f, -0.44f, -0.51f, -0.95f, -0.62f, -1.5f)
                horizontalLineToRelative(2.12f)
                close()
            }
        }.build()
        return _HeatPump!!
    }

@Suppress("ObjectPropertyName")
private var _HeatPump: ImageVector? = null
