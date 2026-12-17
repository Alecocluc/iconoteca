package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Food20: ImageVector
    get() {
        if (_Food20 != null) {
            return _Food20!!
        }
        _Food20 = ImageVector.Builder(
            name = "Food20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(10.15f, 3f), end = Offset(23.58f, 7.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 11f, 6.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(0.45f)
                lineToRelative(-0.03f, 0.36f)
                lineToRelative(-0.17f, 2.04f)
                curveToRelative(-0.12f, 1.5f, -0.25f, 3.16f, -0.25f, 3.6f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                curveToRelative(0f, -0.44f, -0.13f, -2.1f, -0.25f, -3.6f)
                arcToRelative(528.07f, 528.07f, 0f, false, false, -0.23f, -2.7f)
                lineTo(16f, 9.48f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF0067BF), start = Offset(2.58f, 3f), end = Offset(16.96f, 8.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 2f)
                curveToRelative(0.29f, 0f, 0.51f, 0.23f, 0.51f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.99f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.99f, -0.03f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, 0.42f)
                curveToRelative(0f, 0.08f, 0.5f, 3.17f, 0.5f, 4.58f)
                arcToRelative(3f, 3f, 0f, false, true, -1.13f, 2.35f)
                curveToRelative(-0.25f, 0.2f, -0.37f, 0.41f, -0.37f, 0.6f)
                verticalLineToRelative(0.5f)
                arcToRelative(318.17f, 318.17f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.19f, -0.12f, -0.4f, -0.37f, -0.6f)
                arcTo(3f, 3f, 0f, false, true, 3.5f, 7f)
                curveToRelative(0f, -1.4f, 0.5f, -4.48f, 0.5f, -4.58f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4.5f, 2f)
                close()
            }
        }.build()
        return _Food20!!
    }

@Suppress("ObjectPropertyName")
private var _Food20: ImageVector? = null
