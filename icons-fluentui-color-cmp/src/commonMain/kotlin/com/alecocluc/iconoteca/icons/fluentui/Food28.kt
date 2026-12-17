package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Food28: ImageVector
    get() {
        if (_Food28 != null) {
            return _Food28!!
        }
        _Food28 = ImageVector.Builder(
            name = "Food28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(14.69f, 3.5f), end = Offset(35.33f, 10.45f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(18.92f, 14.56f)
                lineToRelative(0.04f, -0.56f)
                horizontalLineToRelative(-1.21f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-3.5f)
                arcTo(6.75f, 6.75f, 0f, false, true, 22.75f, 2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.3f, 0.1f, 1.93f, 0.2f, 3.83f)
                verticalLineToRelative(0.07f)
                curveToRelative(0.14f, 2.38f, 0.3f, 5.13f, 0.3f, 5.85f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                curveToRelative(0f, -0.65f, 0.13f, -3.11f, 0.25f, -5.38f)
                lineToRelative(0.17f, -3.06f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(3.62f, 3.5f), end = Offset(25.2f, 11.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 2.79f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 1.75f, 0.1f)
                verticalLineToRelative(5.86f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.88f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 1.76f, -0.09f)
                curveToRelative(0.07f, 0.72f, 0.49f, 4.79f, 0.49f, 6.71f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.51f, 3.36f)
                curveToRelative(-0.33f, 0.3f, -0.49f, 0.6f, -0.49f, 0.86f)
                verticalLineToRelative(0.78f)
                curveToRelative(0.04f, 0.6f, 0.5f, 7.28f, 0.5f, 8.5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(312.24f, 312.24f, 0f, false, true, 0.5f, -8.55f)
                verticalLineToRelative(-0.73f)
                curveToRelative(0f, -0.25f, -0.16f, -0.56f, -0.49f, -0.86f)
                arcTo(4.5f, 4.5f, 0f, false, true, 5f, 9.5f)
                curveToRelative(0f, -1.92f, 0.42f, -5.99f, 0.5f, -6.71f)
                close()
            }
        }.build()
        return _Food28!!
    }

@Suppress("ObjectPropertyName")
private var _Food28: ImageVector? = null
