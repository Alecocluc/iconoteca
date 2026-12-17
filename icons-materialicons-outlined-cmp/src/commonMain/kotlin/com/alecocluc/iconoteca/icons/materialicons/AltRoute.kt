package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AltRoute: ImageVector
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
                moveTo(11f, 6f)
                lineTo(7f, 2f)
                lineTo(3f, 6f)
                horizontalLineToRelative(3.02f)
                curveToRelative(0.02f, 0.81f, 0.08f, 1.54f, 0.19f, 2.17f)
                lineToRelative(1.94f, -0.49f)
                curveTo(8.08f, 7.2f, 8.03f, 6.63f, 8.02f, 6f)
                horizontalLineTo(11f)
                close()
                moveToRelative(10f, 0f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(2.99f)
                curveToRelative(-0.1f, 3.68f, -1.28f, 4.75f, -2.54f, 5.88f)
                curveToRelative(-0.5f, 0.44f, -1.01f, 0.92f, -1.45f, 1.55f)
                curveToRelative(-0.34f, -0.49f, -0.73f, -0.88f, -1.13f, -1.24f)
                lineTo(9.46f, 13.6f)
                curveToRelative(0.93f, 0.85f, 1.54f, 1.54f, 1.54f, 3.4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -2.02f, 0.71f, -2.66f, 1.79f, -3.63f)
                curveToRelative(1.38f, -1.24f, 3.08f, -2.78f, 3.2f, -7.37f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _AltRoute!!
    }

@Suppress("ObjectPropertyName")
private var _AltRoute: ImageVector? = null
