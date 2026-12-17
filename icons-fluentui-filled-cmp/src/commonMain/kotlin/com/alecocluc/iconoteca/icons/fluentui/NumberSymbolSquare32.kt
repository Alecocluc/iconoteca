package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbolSquare32: ImageVector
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
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.85f, 18f)
                lineToRelative(0.84f, -4f)
                horizontalLineToRelative(3.46f)
                lineToRelative(-0.84f, 4f)
                horizontalLineToRelative(-3.46f)
                close()
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(7.98f, 7.2f)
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
                arcToRelative(1f, 1f, 0f, false, true, 1.96f, 0.4f)
                close()
            }
        }.build()
        return _NumberSymbolSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolSquare32: ImageVector? = null
