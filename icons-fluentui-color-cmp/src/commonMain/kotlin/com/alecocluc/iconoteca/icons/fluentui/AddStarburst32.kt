package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AddStarburst32: ImageVector
    get() {
        if (_AddStarburst32 != null) {
            return _AddStarburst32!!
        }
        _AddStarburst32 = ImageVector.Builder(
            name = "AddStarburst32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFC470), 0.25f to Color(0xFFFF835C), 0.55f to Color(0xFFF24A9D), 0.81f to Color(0xFFB339F0), center = Offset(35.41f, 35.37f), radius = 66.3157f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16.01f, 30.98f)
                curveToRelative(-0.39f, 0f, -0.75f, -0.18f, -1f, -0.48f)
                lineToRelative(-2.15f, -2.78f)
                lineToRelative(-3.26f, 1.33f)
                curveToRelative(-0.36f, 0.15f, -0.76f, 0.12f, -1.1f, -0.08f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.62f, -0.91f)
                lineToRelative(-0.48f, -3.49f)
                lineToRelative(-3.48f, -0.48f)
                arcToRelative(1.23f, 1.23f, 0f, false, true, -0.9f, -0.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.08f, -1.1f)
                lineToRelative(1.32f, -3.26f)
                lineToRelative(-2.78f, -2.16f)
                arcToRelative(1.27f, 1.27f, 0f, false, true, 0f, -1.98f)
                lineToRelative(2.78f, -2.16f)
                lineToRelative(-1.32f, -3.26f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.98f, -1.7f)
                lineToRelative(3.48f, -0.48f)
                lineToRelative(0.48f, -3.48f)
                curveToRelative(0.05f, -0.4f, 0.28f, -0.72f, 0.61f, -0.91f)
                curveToRelative(0.35f, -0.2f, 0.75f, -0.22f, 1.1f, -0.07f)
                lineToRelative(3.27f, 1.32f)
                lineToRelative(2.16f, -2.78f)
                curveToRelative(0.48f, -0.61f, 1.5f, -0.61f, 1.97f, 0f)
                lineToRelative(2.16f, 2.78f)
                lineToRelative(3.26f, -1.32f)
                arcToRelative(1.23f, 1.23f, 0f, false, true, 1.7f, 0.98f)
                lineToRelative(0.49f, 3.49f)
                lineToRelative(3.48f, 0.48f)
                curveToRelative(0.39f, 0.05f, 0.72f, 0.28f, 0.9f, 0.6f)
                curveToRelative(0.2f, 0.35f, 0.23f, 0.75f, 0.08f, 1.1f)
                lineToRelative(-1.32f, 3.27f)
                lineTo(30.52f, 15f)
                arcToRelative(1.27f, 1.27f, 0f, false, true, 0f, 1.98f)
                lineToRelative(-2.78f, 2.16f)
                lineToRelative(1.33f, 3.26f)
                curveToRelative(0.15f, 0.36f, 0.12f, 0.76f, -0.08f, 1.09f)
                curveToRelative(-0.2f, 0.34f, -0.53f, 0.56f, -0.91f, 0.62f)
                lineToRelative(-3.5f, 0.48f)
                lineToRelative(-0.47f, 3.49f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.7f, 0.99f)
                lineToRelative(-3.27f, -1.33f)
                lineToRelative(-2.16f, 2.78f)
                curveToRelative(-0.24f, 0.31f, -0.6f, 0.48f, -0.99f, 0.48f)
                lineToRelative(0.02f, -0.02f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.02f to Color(0xFFFFC8D7), 0.81f to Color(0xFFFFFFFF), start = Offset(22.03f, 26.95f), end = Offset(7.34f, 17.44f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(15f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _AddStarburst32!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst32: ImageVector? = null
