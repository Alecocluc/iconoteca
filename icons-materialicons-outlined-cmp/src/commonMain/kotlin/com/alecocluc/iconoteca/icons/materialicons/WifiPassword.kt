package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WifiPassword: ImageVector
    get() {
        if (_WifiPassword != null) {
            return _WifiPassword!!
        }
        _WifiPassword = ImageVector.Builder(
            name = "WifiPassword",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 8.98f)
                lineToRelative(-2.12f, 2.13f)
                curveTo(19.35f, 8.57f, 15.85f, 7f, 12f, 7f)
                reflectiveCurveToRelative(-7.35f, 1.57f, -9.88f, 4.11f)
                lineTo(0f, 8.98f)
                curveTo(3.07f, 5.9f, 7.31f, 4f, 12f, 4f)
                reflectiveCurveToRelative(8.93f, 1.9f, 12f, 4.98f)
                close()
                moveTo(4.24f, 13.22f)
                lineToRelative(2.12f, 2.12f)
                arcTo(7.967f, 7.967f, 0f, false, true, 12f, 13f)
                curveToRelative(2.2f, 0f, 4.2f, 0.9f, 5.64f, 2.35f)
                lineToRelative(2.12f, -2.12f)
                curveTo(17.78f, 11.23f, 15.03f, 10f, 12f, 10f)
                curveToRelative(-3.03f, 0f, -5.78f, 1.23f, -7.76f, 3.22f)
                close()
                moveTo(24f, 20f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(-2f, -2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-10f, -2f)
                curveToRelative(-1.38f, 0f, -2.63f, 0.56f, -3.53f, 1.46f)
                lineTo(12f, 21f)
                lineToRelative(3.53f, -3.54f)
                arcTo(4.98f, 4.98f, 0f, false, false, 12f, 16f)
                close()
            }
        }.build()
        return _WifiPassword!!
    }

@Suppress("ObjectPropertyName")
private var _WifiPassword: ImageVector? = null
