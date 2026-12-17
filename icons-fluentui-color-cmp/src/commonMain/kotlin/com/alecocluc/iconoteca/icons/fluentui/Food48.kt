package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Food48: ImageVector
    get() {
        if (_Food48 != null) {
            return _Food48!!
        }
        _Food48 = ImageVector.Builder(
            name = "Food48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(23.85f, 6.5f), end = Offset(57.91f, 17.84f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(30.85f, 24.91f)
                lineToRelative(0.06f, -0.91f)
                horizontalLineToRelative(-1.66f)
                arcTo(3.25f, 3.25f, 0f, false, true, 26f, 20.75f)
                verticalLineToRelative(-5.5f)
                curveTo(26f, 9.04f, 31.04f, 4f, 37.25f, 4f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.49f, 0.19f, 3.2f, 0.4f, 6.37f)
                lineToRelative(0.01f, 0.13f)
                curveToRelative(0.27f, 3.96f, 0.59f, 8.54f, 0.59f, 9.75f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                curveToRelative(0f, -1.09f, 0.25f, -5.21f, 0.5f, -8.98f)
                lineToRelative(0.35f, -5.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(5.69f, 6.5f), end = Offset(41.66f, 19.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.61f, 4f)
                curveToRelative(-0.64f, 0f, -1.26f, 0.46f, -1.36f, 1.18f)
                curveTo(9.1f, 6.12f, 8f, 13.67f, 8f, 17f)
                curveToRelative(0f, 2.2f, 0.95f, 4.17f, 2.45f, 5.54f)
                curveToRelative(0.7f, 0.64f, 1.05f, 1.28f, 1.05f, 1.85f)
                verticalLineToRelative(0.12f)
                curveToRelative(-0.1f, 1.17f, -1f, 12.47f, -1f, 14.49f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                arcToRelative(461.83f, 461.83f, 0f, false, false, -1f, -14.61f)
                curveToRelative(0f, -0.57f, 0.36f, -1.21f, 1.05f, -1.85f)
                arcTo(7.48f, 7.48f, 0f, false, false, 23f, 17f)
                curveToRelative(0f, -3.33f, -1.1f, -10.88f, -1.25f, -11.82f)
                arcTo(1.38f, 1.38f, 0f, false, false, 20.4f, 4f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(-0.8f, 0f, -1.37f, 0.65f, -1.37f, 1.37f)
                verticalLineToRelative(10.51f)
                arcToRelative(1.12f, 1.12f, 0f, true, true, -2.24f, 0f)
                verticalLineTo(5.32f)
                arcToRelative(1.26f, 1.26f, 0f, true, false, -2.52f, 0.05f)
                verticalLineToRelative(10.51f)
                arcToRelative(1.12f, 1.12f, 0f, true, true, -2.24f, 0f)
                verticalLineTo(5.37f)
                curveTo(12f, 4.65f, 11.43f, 4f, 10.63f, 4f)
                horizontalLineToRelative(-0.02f)
                close()
            }
        }.build()
        return _Food48!!
    }

@Suppress("ObjectPropertyName")
private var _Food48: ImageVector? = null
