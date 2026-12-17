package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbolSquare32: ImageVector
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
                moveTo(15.48f, 10.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.96f, -0.4f)
                lineToRelative(-0.46f, 2.2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.65f)
                lineToRelative(-0.84f, 4f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.4f)
                lineToRelative(-0.38f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, 0.4f)
                lineToRelative(0.46f, -2.2f)
                horizontalLineToRelative(3.46f)
                lineToRelative(-0.38f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, 0.4f)
                lineToRelative(0.46f, -2.2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.65f)
                lineToRelative(0.84f, -4f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.4f)
                lineToRelative(0.38f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.96f, -0.4f)
                lineToRelative(-0.46f, 2.2f)
                horizontalLineTo(15.1f)
                lineToRelative(0.38f, -1.8f)
                close()
                moveTo(13.85f, 18f)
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
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
        }.build()
        return _NumberSymbolSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolSquare32: ImageVector? = null
