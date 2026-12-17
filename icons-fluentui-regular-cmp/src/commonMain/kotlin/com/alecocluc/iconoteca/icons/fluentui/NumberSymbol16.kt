package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbol16: ImageVector
    get() {
        if (_NumberSymbol16 != null) {
            return _NumberSymbol16!!
        }
        _NumberSymbol16 = ImageVector.Builder(
            name = "NumberSymbol16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, -0.19f)
                lineTo(5.55f, 5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.86f)
                lineToRelative(-0.73f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.95f)
                lineTo(4f, 13.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.18f)
                lineTo(5.46f, 11f)
                horizontalLineToRelative(3.98f)
                lineToRelative(-0.43f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.19f)
                lineToRelative(0.47f, -2.59f)
                horizontalLineToRelative(2.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.86f)
                lineToRelative(0.73f, -4f)
                horizontalLineToRelative(2.13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-1.95f)
                lineTo(12f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.98f, -0.19f)
                lineToRelative(-0.47f, 2.6f)
                horizontalLineTo(6.55f)
                lineTo(7f, 2.58f)
                close()
                moveTo(6.36f, 6f)
                horizontalLineToRelative(3.99f)
                lineToRelative(-0.73f, 4f)
                horizontalLineTo(5.64f)
                lineToRelative(0.73f, -4f)
                close()
            }
        }.build()
        return _NumberSymbol16!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol16: ImageVector? = null
