package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.NumberSymbolSquare20: ImageVector
    get() {
        if (_NumberSymbolSquare20 != null) {
            return _NumberSymbolSquare20!!
        }
        _NumberSymbolSquare20 = ImageVector.Builder(
            name = "NumberSymbolSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.03f to Color(0xFFE67EEA), 0.44f to Color(0xFFAD64D7), 1f to Color(0xFF794DC5), start = Offset(6.41f, 3f), end = Offset(14.09f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(7.9f, 6.31f), end = Offset(13.96f, 16.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.1f, 6.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.39f, 0.6f)
                lineTo(9.19f, 8f)
                horizontalLineToRelative(2.48f)
                lineTo(12f, 6.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.2f)
                lineToRelative(-0.3f, 1.4f)
                horizontalLineToRelative(0.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.02f)
                lineToRelative(-0.43f, 2f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(-0.34f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, -0.2f)
                lineToRelative(0.3f, -1.4f)
                horizontalLineTo(8.33f)
                lineTo(8f, 13.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, -0.2f)
                lineToRelative(0.3f, -1.4f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.02f)
                lineToRelative(0.43f, -2f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.17f)
                lineToRelative(0.34f, -1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.39f)
                close()
                moveTo(8.55f, 11f)
                horizontalLineToRelative(2.47f)
                lineToRelative(0.43f, -2f)
                horizontalLineTo(8.98f)
                lineToRelative(-0.43f, 2f)
                close()
            }
        }.build()
        return _NumberSymbolSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolSquare20: ImageVector? = null
