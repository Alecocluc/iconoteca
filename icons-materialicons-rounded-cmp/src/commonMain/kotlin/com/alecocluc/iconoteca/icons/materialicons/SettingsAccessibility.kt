package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsAccessibility: ImageVector
    get() {
        if (_SettingsAccessibility != null) {
            return _SettingsAccessibility!!
        }
        _SettingsAccessibility = ImageVector.Builder(
            name = "SettingsAccessibility",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.74f, 4.96f)
                curveToRelative(-0.13f, -0.53f, -0.67f, -0.85f, -1.2f, -0.73f)
                curveToRelative(-2.38f, 0.54f, -5.05f, 0.77f, -7.54f, 0.77f)
                reflectiveCurveToRelative(-5.16f, -0.23f, -7.54f, -0.76f)
                curveToRelative(-0.54f, -0.12f, -1.07f, 0.19f, -1.2f, 0.73f)
                lineToRelative(-0.02f, 0.05f)
                curveToRelative(-0.13f, 0.54f, 0.19f, 1.1f, 0.73f, 1.22f)
                curveToRelative(1.62f, 0.37f, 3.37f, 0.62f, 5.03f, 0.76f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(7f)
                curveToRelative(1.66f, -0.14f, 3.41f, -0.39f, 5.03f, -0.76f)
                curveToRelative(0.54f, -0.12f, 0.86f, -0.68f, 0.73f, -1.22f)
                lineToRelative(-0.02f, -0.06f)
                close()
                moveTo(12f, 4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(8f, 24f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _SettingsAccessibility!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsAccessibility: ImageVector? = null
