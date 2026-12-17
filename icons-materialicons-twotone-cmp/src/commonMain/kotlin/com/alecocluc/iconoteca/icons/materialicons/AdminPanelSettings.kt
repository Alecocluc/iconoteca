package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AdminPanelSettings: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveToRelative(16f, 7.58f)
                lineToRelative(-5.5f, -2.4f)
                lineTo(5f, 7.58f)
                verticalLineToRelative(3.6f)
                curveToRelative(0f, 3.5f, 2.33f, 6.74f, 5.5f, 7.74f)
                curveToRelative(0.25f, -0.08f, 0.49f, -0.2f, 0.73f, -0.3f)
                curveToRelative(-0.15f, -0.51f, -0.23f, -1.06f, -0.23f, -1.62f)
                curveToRelative(0f, -2.97f, 2.16f, -5.43f, 5f, -5.91f)
                verticalLineTo(7.58f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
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
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.88f, 15.5f)
                arcToRelative(1.12f, 1.12f, 0f, true, false, 2.24f, 0f)
                arcToRelative(1.12f, 1.12f, 0f, true, false, -2.24f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 11.09f)
                verticalLineTo(6.27f)
                lineTo(10.5f, 3f)
                lineTo(3f, 6.27f)
                verticalLineToRelative(4.91f)
                curveToRelative(0f, 4.54f, 3.2f, 8.79f, 7.5f, 9.82f)
                curveToRelative(0.55f, -0.13f, 1.08f, -0.32f, 1.6f, -0.55f)
                arcTo(5.973f, 5.973f, 0f, false, false, 17f, 23f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                curveToRelative(0f, -2.97f, -2.16f, -5.43f, -5f, -5.91f)
                close()
                moveTo(11f, 17f)
                curveToRelative(0f, 0.56f, 0.08f, 1.11f, 0.23f, 1.62f)
                curveToRelative(-0.24f, 0.11f, -0.48f, 0.22f, -0.73f, 0.3f)
                curveToRelative(-3.17f, -1f, -5.5f, -4.24f, -5.5f, -7.74f)
                verticalLineToRelative(-3.6f)
                lineToRelative(5.5f, -2.4f)
                lineToRelative(5.5f, 2.4f)
                verticalLineToRelative(3.51f)
                curveToRelative(-2.84f, 0.48f, -5f, 2.94f, -5f, 5.91f)
                close()
                moveToRelative(6f, 4f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                reflectiveCurveToRelative(1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 17.5f)
                curveToRelative(-0.73f, 0f, -2.19f, 0.36f, -2.24f, 1.08f)
                curveToRelative(0.5f, 0.71f, 1.32f, 1.17f, 2.24f, 1.17f)
                reflectiveCurveToRelative(1.74f, -0.46f, 2.24f, -1.17f)
                curveToRelative(-0.05f, -0.72f, -1.51f, -1.08f, -2.24f, -1.08f)
                close()
            }
        }.build()
        return _AdminPanelSettings!!
    }

@Suppress("ObjectPropertyName")
private var _AdminPanelSettings: ImageVector? = null
