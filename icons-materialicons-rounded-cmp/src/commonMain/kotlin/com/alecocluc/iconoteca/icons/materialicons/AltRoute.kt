package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AltRoute: ImageVector
    get() {
        if (_AltRoute != null) {
            return _AltRoute!!
        }
        _AltRoute = ImageVector.Builder(
            name = "AltRoute",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.78f, 11.16f)
                lineToRelative(-1.42f, 1.42f)
                arcToRelative(7.282f, 7.282f, 0f, false, true, -1.79f, -2.94f)
                lineToRelative(1.94f, -0.49f)
                curveToRelative(0.32f, 0.89f, 0.77f, 1.5f, 1.27f, 2.01f)
                close()
                moveToRelative(0.37f, -6.01f)
                lineToRelative(-2.8f, -2.8f)
                curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0f)
                lineToRelative(-2.79f, 2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                horizontalLineToRelative(1.81f)
                curveToRelative(0.02f, 0.81f, 0.08f, 1.54f, 0.19f, 2.17f)
                lineToRelative(1.94f, -0.49f)
                curveTo(8.08f, 7.2f, 8.03f, 6.63f, 8.02f, 6f)
                horizontalLineTo(9.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.85f)
                close()
                moveToRelative(10f, 0f)
                lineToRelative(-2.79f, -2.79f)
                curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0f)
                lineToRelative(-2.79f, 2.79f)
                curveToRelative(-0.32f, 0.31f, -0.1f, 0.85f, 0.35f, 0.85f)
                horizontalLineToRelative(1.78f)
                curveToRelative(-0.1f, 3.68f, -1.28f, 4.75f, -2.54f, 5.88f)
                curveToRelative(-0.5f, 0.44f, -1.01f, 0.92f, -1.45f, 1.55f)
                curveToRelative(-0.34f, -0.49f, -0.73f, -0.88f, -1.13f, -1.24f)
                lineTo(9.46f, 13.6f)
                curveToRelative(0.93f, 0.85f, 1.54f, 1.54f, 1.54f, 3.4f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -2.02f, 0.71f, -2.66f, 1.79f, -3.63f)
                curveToRelative(1.38f, -1.24f, 3.08f, -2.78f, 3.2f, -7.37f)
                horizontalLineToRelative(1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, -0.85f)
                close()
            }
        }.build()
        return _AltRoute!!
    }

@Suppress("ObjectPropertyName")
private var _AltRoute: ImageVector? = null
