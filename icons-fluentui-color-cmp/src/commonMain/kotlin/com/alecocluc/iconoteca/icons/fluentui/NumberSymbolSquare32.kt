package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.NumberSymbolSquare32: ImageVector
    get() {
        if (_NumberSymbolSquare32 != null) {
            return _NumberSymbolSquare32!!
        }
        _NumberSymbolSquare32 = ImageVector.Builder(
            name = "NumberSymbolSquare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(3.93f, 7.88f), end = Offset(24.36f, 24.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.03f to Color(0xFFE67EEA), 0.44f to Color(0xFFAD64D7), 1f to Color(0xFF794DC5), start = Offset(9.34f, 3f), end = Offset(23.6f, 29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(12.32f, 9.54f), end = Offset(22.93f, 27.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.7f, 9.02f)
                arcToRelative(1f, 1f, 0f, false, true, 0.78f, 1.18f)
                lineTo(15.1f, 12f)
                horizontalLineToRelative(3.46f)
                lineToRelative(0.46f, -2.2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.96f, 0.4f)
                lineTo(20.6f, 12f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1.81f)
                lineToRelative(-0.84f, 4f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2.06f)
                lineToRelative(-0.46f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.96f, -0.4f)
                lineToRelative(0.38f, -1.8f)
                horizontalLineToRelative(-3.46f)
                lineToRelative(-0.46f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.96f, -0.4f)
                lineToRelative(0.38f, -1.8f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.81f)
                lineToRelative(0.84f, -4f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.06f)
                lineToRelative(0.46f, -2.2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.18f, -0.78f)
                close()
                moveTo(14.7f, 14f)
                lineToRelative(-0.84f, 4f)
                horizontalLineToRelative(3.46f)
                lineToRelative(0.84f, -4f)
                horizontalLineToRelative(-3.46f)
                close()
            }
        }.build()
        return _NumberSymbolSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolSquare32: ImageVector? = null
