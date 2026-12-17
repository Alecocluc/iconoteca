package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.WrenchScrewdriver32: ImageVector
    get() {
        if (_WrenchScrewdriver32 != null) {
            return _WrenchScrewdriver32!!
        }
        _WrenchScrewdriver32 = ImageVector.Builder(
            name = "WrenchScrewdriver32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2BDABE), 0.85f to Color(0xFF0067BF), start = Offset(25.83f, 0.52f), end = Offset(21.76f, 26.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.93f, 0.63f)
                lineToRelative(-1f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 0.74f)
                lineTo(21f, 9.2f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                verticalLineTo(9.2f)
                lineToRelative(0.93f, -2.33f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -0.74f)
                lineToRelative(-1f, -2.5f)
                arcTo(1f, 1f, 0f, false, false, 25f, 3f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(29f, 29.21f), end = Offset(18.79f, 18.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 19.5f)
                verticalLineToRelative(4f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(21.03f, 16.97f), end = Offset(22.27f, 20.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineTo(18f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2BDABE), 1f to Color(0xFF0067BF), start = Offset(14.67f, -1.55f), end = Offset(6.06f, 29.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.58f, 3.52f)
                arcToRelative(1f, 1f, 0f, false, true, 0.42f, 0.82f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineTo(4.34f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, -0.94f)
                arcTo(7f, 7f, 0f, false, true, 13f, 16.33f)
                verticalLineTo(26f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineToRelative(-9.67f)
                arcTo(7f, 7f, 0f, false, true, 7.67f, 3.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 0.12f)
                close()
            }
        }.build()
        return _WrenchScrewdriver32!!
    }

@Suppress("ObjectPropertyName")
private var _WrenchScrewdriver32: ImageVector? = null
