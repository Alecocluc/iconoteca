package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Shield48: ImageVector
    get() {
        if (_Shield48 != null) {
            return _Shield48!!
        }
        _Shield48 = ImageVector.Builder(
            name = "Shield48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), 0.68f to Color(0xFF5750E2), 0.86f to Color(0xFFCC23D1), center = Offset(-8.1462f, -18.5032f), radius = 95.1985f, tileMode = TileMode.Clamp),
            ) {
                moveTo(24.86f, 4.35f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.73f, 0f)
                curveToRelative(-2.75f, 2.64f, -6.68f, 4.08f, -10.03f, 4.84f)
                arcToRelative(35.66f, 35.66f, 0f, false, true, -5.86f, 0.81f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(-0.68f, 0.02f, -1.22f, 0.57f, -1.22f, 1.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 4.84f, 1.24f, 9.66f, 4.1f, 13.77f)
                curveToRelative(2.86f, 4.13f, 7.29f, 7.47f, 13.53f, 9.42f)
                curveToRelative(0.24f, 0.08f, 0.5f, 0.08f, 0.74f, 0f)
                curveTo(36.94f, 40.02f, 42f, 30.5f, 42f, 21f)
                verticalLineToRelative(-9.75f)
                curveToRelative(0f, -0.68f, -0.54f, -1.23f, -1.22f, -1.25f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(9.38f, 9.38f, 0f, false, true, -0.41f, -0.02f)
                lineToRelative(-1.25f, -0.1f)
                curveToRelative(-1.06f, -0.11f, -2.54f, -0.32f, -4.2f, -0.7f)
                curveToRelative(-3.35f, -0.75f, -7.28f, -2.19f, -10.04f, -4.83f)
                close()
            }
        }.build()
        return _Shield48!!
    }

@Suppress("ObjectPropertyName")
private var _Shield48: ImageVector? = null
