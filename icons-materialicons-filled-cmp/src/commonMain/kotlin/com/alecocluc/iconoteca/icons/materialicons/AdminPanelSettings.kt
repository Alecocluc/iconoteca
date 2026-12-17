package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AdminPanelSettings: ImageVector
    get() {
        if (_AdminPanelSettings != null) {
            return _AdminPanelSettings!!
        }
        _AdminPanelSettings = ImageVector.Builder(
            name = "AdminPanelSettings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 11f)
                curveToRelative(0.34f, 0f, 0.67f, 0.04f, 1f, 0.09f)
                verticalLineTo(6.27f)
                lineTo(10.5f, 3f)
                lineTo(3f, 6.27f)
                verticalLineToRelative(4.91f)
                curveToRelative(0f, 4.54f, 3.2f, 8.79f, 7.5f, 9.82f)
                curveToRelative(0.55f, -0.13f, 1.08f, -0.32f, 1.6f, -0.55f)
                curveToRelative(-0.69f, -0.98f, -1.1f, -2.17f, -1.1f, -3.45f)
                curveToRelative(0f, -3.31f, 2.69f, -6f, 6f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 13f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(0f, 1.38f)
                curveToRelative(0.62f, 0f, 1.12f, 0.51f, 1.12f, 1.12f)
                reflectiveCurveToRelative(-0.51f, 1.12f, -1.12f, 1.12f)
                reflectiveCurveToRelative(-1.12f, -0.51f, -1.12f, -1.12f)
                reflectiveCurveToRelative(0.5f, -1.12f, 1.12f, -1.12f)
                close()
                moveToRelative(0f, 5.37f)
                curveToRelative(-0.93f, 0f, -1.74f, -0.46f, -2.24f, -1.17f)
                curveToRelative(0.05f, -0.72f, 1.51f, -1.08f, 2.24f, -1.08f)
                reflectiveCurveToRelative(2.19f, 0.36f, 2.24f, 1.08f)
                curveToRelative(-0.5f, 0.71f, -1.31f, 1.17f, -2.24f, 1.17f)
                close()
            }
        }.build()
        return _AdminPanelSettings!!
    }

@Suppress("ObjectPropertyName")
private var _AdminPanelSettings: ImageVector? = null
