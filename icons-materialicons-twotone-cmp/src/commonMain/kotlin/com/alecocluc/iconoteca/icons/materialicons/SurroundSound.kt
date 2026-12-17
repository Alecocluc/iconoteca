package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SurroundSound: ImageVector
    get() {
        if (_SurroundSound != null) {
            return _SurroundSound!!
        }
        _SurroundSound = ImageVector.Builder(
            name = "SurroundSound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 18f)
                horizontalLineToRelative(16f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
                moveTo(16.94f, 7.06f)
                curveTo(18.32f, 8.41f, 19f, 10.21f, 19f, 12f)
                reflectiveCurveToRelative(-0.68f, 3.59f, -2.05f, 4.95f)
                lineToRelative(-1.23f, -1.23f)
                arcTo(5.262f, 5.262f, 0f, false, false, 17.25f, 12f)
                curveToRelative(0f, -1.35f, -0.52f, -2.69f, -1.54f, -3.71f)
                lineToRelative(1.23f, -1.23f)
                close()
                moveTo(12f, 8.5f)
                curveToRelative(1.93f, 0f, 3.5f, 1.57f, 3.5f, 3.5f)
                reflectiveCurveToRelative(-1.57f, 3.5f, -3.5f, 3.5f)
                reflectiveCurveToRelative(-3.5f, -1.57f, -3.5f, -3.5f)
                reflectiveCurveToRelative(1.57f, -3.5f, 3.5f, -3.5f)
                close()
                moveTo(7.05f, 7.05f)
                lineToRelative(1.23f, 1.23f)
                arcTo(5.305f, 5.305f, 0f, false, false, 6.75f, 12f)
                curveToRelative(0f, 1.35f, 0.52f, 2.69f, 1.54f, 3.71f)
                lineToRelative(-1.23f, 1.23f)
                curveTo(5.68f, 15.59f, 5f, 13.79f, 5f, 12f)
                reflectiveCurveToRelative(0.68f, -3.59f, 2.05f, -4.95f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.29f, 15.71f)
                arcTo(5.233f, 5.233f, 0f, false, true, 6.75f, 12f)
                curveToRelative(0f, -1.35f, 0.52f, -2.69f, 1.53f, -3.72f)
                lineTo(7.05f, 7.05f)
                curveTo(5.68f, 8.41f, 5f, 10.21f, 5f, 12f)
                reflectiveCurveToRelative(0.68f, 3.59f, 2.06f, 4.94f)
                lineToRelative(1.23f, -1.23f)
                close()
                moveTo(12f, 15.5f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                reflectiveCurveTo(13.93f, 8.5f, 12f, 8.5f)
                reflectiveCurveTo(8.5f, 10.07f, 8.5f, 12f)
                reflectiveCurveToRelative(1.57f, 3.5f, 3.5f, 3.5f)
                close()
                moveToRelative(0f, -5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(3.72f, 5.22f)
                lineToRelative(1.23f, 1.23f)
                curveTo(18.32f, 15.59f, 19f, 13.79f, 19f, 12f)
                reflectiveCurveToRelative(-0.68f, -3.59f, -2.06f, -4.94f)
                lineToRelative(-1.23f, 1.23f)
                arcTo(5.233f, 5.233f, 0f, false, true, 17.25f, 12f)
                curveToRelative(0f, 1.35f, -0.52f, 2.69f, -1.53f, 3.72f)
                close()
            }
        }.build()
        return _SurroundSound!!
    }

@Suppress("ObjectPropertyName")
private var _SurroundSound: ImageVector? = null
