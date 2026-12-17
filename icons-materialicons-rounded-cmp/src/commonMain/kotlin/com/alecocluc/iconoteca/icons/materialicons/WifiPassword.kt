package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WifiPassword: ImageVector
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
                moveTo(18.49f, 12.13f)
                arcTo(10.899f, 10.899f, 0f, false, false, 12f, 10f)
                curveToRelative(-2.43f, 0f, -4.67f, 0.79f, -6.49f, 2.13f)
                curveToRelative(-0.72f, 0.53f, -0.76f, 1.6f, -0.13f, 2.24f)
                curveToRelative(0.53f, 0.54f, 1.37f, 0.57f, 1.98f, 0.12f)
                arcTo(7.925f, 7.925f, 0f, false, true, 12f, 13f)
                curveToRelative(1.73f, 0f, 3.33f, 0.55f, 4.64f, 1.49f)
                curveToRelative(0.62f, 0.44f, 1.45f, 0.41f, 1.98f, -0.12f)
                curveToRelative(0.64f, -0.64f, 0.6f, -1.71f, -0.13f, -2.24f)
                close()
                moveToRelative(4.31f, -4.24f)
                curveTo(19.86f, 5.46f, 16.1f, 4f, 12f, 4f)
                reflectiveCurveTo(4.14f, 5.46f, 1.2f, 7.89f)
                curveToRelative(-0.67f, 0.55f, -0.71f, 1.58f, -0.09f, 2.21f)
                curveToRelative(0.55f, 0.55f, 1.42f, 0.58f, 2.02f, 0.09f)
                arcToRelative(13.927f, 13.927f, 0f, false, true, 17.74f, 0f)
                curveToRelative(0.6f, 0.49f, 1.47f, 0.46f, 2.02f, -0.09f)
                curveToRelative(0.62f, -0.63f, 0.58f, -1.66f, -0.09f, -2.21f)
                close()
                moveTo(12f, 16f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(11f, 3f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _WifiPassword!!
    }

@Suppress("ObjectPropertyName")
private var _WifiPassword: ImageVector? = null
