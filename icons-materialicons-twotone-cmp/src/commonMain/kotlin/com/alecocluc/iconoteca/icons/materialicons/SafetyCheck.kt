package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SafetyCheck: ImageVector
    get() {
        if (_SafetyCheck != null) {
            return _SafetyCheck!!
        }
        _SafetyCheck = ImageVector.Builder(
            name = "SafetyCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4.14f)
                lineTo(6f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 4f, 2.55f, 7.7f, 6f, 8.83f)
                curveToRelative(3.45f, -1.13f, 6f, -4.82f, 6f, -8.83f)
                verticalLineToRelative(-4.7f)
                lineToRelative(-6f, -2.25f)
                close()
                moveTo(12f, 17f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
                moveToRelative(1.65f, -2.65f)
                lineTo(11.5f, 12.2f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.79f)
                lineToRelative(1.85f, 1.85f)
                lineToRelative(-0.7f, 0.71f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                lineTo(4f, 5f)
                verticalLineToRelative(6.09f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(4.59f, -1.15f, 8f, -5.86f, 8f, -10.91f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                close()
                moveToRelative(6f, 9.09f)
                curveToRelative(0f, 4f, -2.55f, 7.7f, -6f, 8.83f)
                curveToRelative(-3.45f, -1.13f, -6f, -4.82f, -6f, -8.83f)
                verticalLineToRelative(-4.7f)
                lineToRelative(6f, -2.25f)
                lineToRelative(6f, 2.25f)
                verticalLineToRelative(4.7f)
                close()
                moveTo(12f, 7f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(1.65f, 7.35f)
                lineTo(11.5f, 12.2f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.79f)
                lineToRelative(1.85f, 1.85f)
                lineToRelative(-0.7f, 0.71f)
                close()
            }
        }.build()
        return _SafetyCheck!!
    }

@Suppress("ObjectPropertyName")
private var _SafetyCheck: ImageVector? = null
