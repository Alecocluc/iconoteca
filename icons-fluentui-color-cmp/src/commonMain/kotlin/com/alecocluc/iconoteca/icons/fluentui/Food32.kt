package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Food32: ImageVector
    get() {
        if (_Food32 != null) {
            return _Food32!!
        }
        _Food32 = ImageVector.Builder(
            name = "Food32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(16.46f, 3.75f), end = Offset(40.69f, 11.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25.5f, 2f)
                arcTo(7.5f, 7.5f, 0f, false, false, 18f, 9.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(0.39f)
                lineToRelative(-0.43f, 4.26f)
                curveToRelative(-0.23f, 2.37f, -0.46f, 4.9f, -0.46f, 5.74f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                curveToRelative(0f, -0.98f, -0.32f, -4.03f, -0.59f, -6.63f)
                verticalLineToRelative(-0.12f)
                arcTo(425.1f, 425.1f, 0f, false, true, 27f, 15f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(2.15f, 3.75f), end = Offset(29.97f, 15.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.97f, 2.77f)
                arcTo(1f, 1f, 0f, false, false, 13.94f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.95f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.99f, 0.04f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6.06f)
                arcToRelative(1f, 1f, 0f, false, true, -1.99f, -0.05f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.98f, -0.24f)
                curveTo(5f, 2.87f, 4f, 7.14f, 4f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 2.27f, 4.7f)
                curveToRelative(0.5f, 0.4f, 0.73f, 0.82f, 0.73f, 1.18f)
                verticalLineTo(16f)
                curveToRelative(-0.07f, 0.5f, -0.31f, 2.59f, -0.55f, 4.75f)
                arcTo(76.48f, 76.48f, 0f, false, false, 6f, 26f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                curveToRelative(0f, -0.84f, -0.23f, -3.13f, -0.45f, -5.25f)
                arcToRelative(461.5f, 461.5f, 0f, false, false, -0.55f, -4.87f)
                curveToRelative(0f, -0.36f, 0.23f, -0.79f, 0.73f, -1.18f)
                arcTo(6f, 6f, 0f, false, false, 16f, 10f)
                curveToRelative(0f, -2.86f, -1f, -7.14f, -1.03f, -7.23f)
                close()
                moveToRelative(-1.08f, -0.76f)
                horizontalLineToRelative(0.02f)
                horizontalLineToRelative(-0.01f)
                close()
            }
        }.build()
        return _Food32!!
    }

@Suppress("ObjectPropertyName")
private var _Food32: ImageVector? = null
