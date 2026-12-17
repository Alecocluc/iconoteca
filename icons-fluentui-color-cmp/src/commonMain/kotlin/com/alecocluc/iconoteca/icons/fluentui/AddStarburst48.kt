package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AddStarburst48: ImageVector
    get() {
        if (_AddStarburst48 != null) {
            return _AddStarburst48!!
        }
        _AddStarburst48 = ImageVector.Builder(
            name = "AddStarburst48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFC470), 0.25f to Color(0xFFFF835C), 0.55f to Color(0xFFF24A9D), 0.81f to Color(0xFFB339F0), center = Offset(52.4713f, 52.4065f), radius = 97.2587f, tileMode = TileMode.Clamp),
            ) {
                moveTo(25.18f, 2.58f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.36f, 0f)
                lineToRelative(-3.4f, 4.36f)
                lineToRelative(-5.1f, -2.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.06f, 1.18f)
                lineToRelative(-0.75f, 5.47f)
                lineToRelative(-5.47f, 0.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.18f, 2.06f)
                lineToRelative(2.08f, 5.1f)
                lineToRelative(-4.36f, 3.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.36f)
                lineToRelative(4.36f, 3.4f)
                lineToRelative(-2.08f, 5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.18f, 2.06f)
                lineToRelative(5.47f, 0.75f)
                lineToRelative(0.75f, 5.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.05f, 1.18f)
                lineToRelative(5.12f, -2.08f)
                lineToRelative(3.39f, 4.36f)
                curveToRelative(0.6f, 0.77f, 1.76f, 0.77f, 2.36f, 0f)
                lineToRelative(3.4f, -4.36f)
                lineToRelative(5.1f, 2.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.05f, -1.18f)
                lineToRelative(0.76f, -5.47f)
                lineToRelative(5.47f, -0.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.18f, -2.06f)
                lineToRelative(-2.08f, -5.1f)
                lineToRelative(4.36f, -3.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.36f)
                lineToRelative(-4.36f, -3.4f)
                lineToRelative(2.08f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.18f, -2.06f)
                lineToRelative(-5.47f, -0.75f)
                lineToRelative(-0.76f, -5.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.05f, -1.18f)
                lineToRelative(-5.1f, 2.08f)
                lineToRelative(-3.4f, -4.36f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.02f to Color(0xFFFFC8D7), 0.81f to Color(0xFFFFFFFF), start = Offset(32.61f, 39.65f), end = Offset(11.63f, 26.05f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(24f, 14f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _AddStarburst48!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst48: ImageVector? = null
