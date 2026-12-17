package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TouchApp: ImageVector
    get() {
        if (_TouchApp != null) {
            return _TouchApp!!
        }
        _TouchApp = ImageVector.Builder(
            name = "TouchApp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.19f, 12.44f)
                lineToRelative(-3.24f, -1.62f)
                curveToRelative(1.29f, -1f, 2.12f, -2.56f, 2.12f, -4.32f)
                curveToRelative(0f, -3.03f, -2.47f, -5.5f, -5.5f, -5.5f)
                reflectiveCurveToRelative(-5.5f, 2.47f, -5.5f, 5.5f)
                curveToRelative(0f, 2.13f, 1.22f, 3.98f, 3f, 4.89f)
                verticalLineToRelative(3.26f)
                curveToRelative(-2.08f, -0.44f, -2.01f, -0.44f, -2.26f, -0.44f)
                curveToRelative(-0.53f, 0f, -1.03f, 0.21f, -1.41f, 0.59f)
                lineTo(4f, 16.22f)
                lineToRelative(5.09f, 5.09f)
                curveToRelative(0.43f, 0.44f, 1.03f, 0.69f, 1.65f, 0.69f)
                horizontalLineToRelative(6.3f)
                curveToRelative(0.98f, 0f, 1.81f, -0.7f, 1.97f, -1.67f)
                lineToRelative(0.8f, -4.71f)
                curveToRelative(0.22f, -1.3f, -0.43f, -2.58f, -1.62f, -3.18f)
                close()
                moveTo(8.07f, 6.5f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                curveToRelative(0f, 0.95f, -0.38f, 1.81f, -1f, 2.44f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(2.44f)
                curveToRelative(-0.62f, -0.63f, -1f, -1.49f, -1f, -2.44f)
                close()
                moveToRelative(9.77f, 8.79f)
                lineToRelative(-0.8f, 4.71f)
                horizontalLineToRelative(-6.3f)
                curveToRelative(-0.09f, 0f, -0.17f, -0.04f, -0.24f, -0.1f)
                lineToRelative(-3.68f, -3.68f)
                lineToRelative(4.25f, 0.89f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.76f)
                lineToRelative(3.46f, 1.73f)
                curveToRelative(0.4f, 0.2f, 0.62f, 0.63f, 0.55f, 1.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(17.3f, 14.23f)
                lineToRelative(-3.46f, -1.73f)
                horizontalLineToRelative(-1.77f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(10.61f)
                lineToRelative(-4.25f, -0.89f)
                lineToRelative(3.68f, 3.68f)
                curveToRelative(0.06f, 0.06f, 0.15f, 0.1f, 0.24f, 0.1f)
                horizontalLineToRelative(6.3f)
                lineToRelative(0.8f, -4.71f)
                curveToRelative(0.07f, -0.43f, -0.15f, -0.86f, -0.54f, -1.06f)
                close()
            }
        }.build()
        return _TouchApp!!
    }

@Suppress("ObjectPropertyName")
private var _TouchApp: ImageVector? = null
