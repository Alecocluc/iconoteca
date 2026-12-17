package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.WrenchScrewdriver24: ImageVector
    get() {
        if (_WrenchScrewdriver24 != null) {
            return _WrenchScrewdriver24!!
        }
        _WrenchScrewdriver24 = ImageVector.Builder(
            name = "WrenchScrewdriver24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2BDABE), 0.85f to Color(0xFF0067BF), start = Offset(19.17f, 0f), end = Offset(15.47f, 20.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.67f, 0.41f)
                lineToRelative(-1f, 2f)
                curveToRelative(-0.11f, 0.23f, -0.1f, 0.5f, 0.02f, 0.71f)
                lineTo(16f, 6.7f)
                verticalLineToRelative(5.8f)
                horizontalLineToRelative(3f)
                verticalLineTo(6.7f)
                lineToRelative(0.9f, -1.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.02f, -0.7f)
                lineToRelative(-1f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.67f, -0.42f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(21f, 22.17f), end = Offset(13.05f, 15.46f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 14.5f)
                verticalLineToRelative(4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(15.93f, 12.73f), end = Offset(16.98f, 15.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.25f, 12f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2BDABE), 1f to Color(0xFF0067BF), start = Offset(11.17f, -1.71f), end = Offset(4.56f, 22.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.83f, 2.21f)
                curveToRelative(0.2f, -0.14f, 0.47f, -0.17f, 0.7f, -0.07f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.5f, 10f)
                verticalLineToRelative(7.32f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, -5.07f, 0f)
                verticalLineToRelative(-7.33f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.51f, -10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0.7f)
                verticalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(2.83f)
                curveToRelative(0f, -0.25f, 0.12f, -0.48f, 0.33f, -0.62f)
                close()
            }
        }.build()
        return _WrenchScrewdriver24!!
    }

@Suppress("ObjectPropertyName")
private var _WrenchScrewdriver24: ImageVector? = null
