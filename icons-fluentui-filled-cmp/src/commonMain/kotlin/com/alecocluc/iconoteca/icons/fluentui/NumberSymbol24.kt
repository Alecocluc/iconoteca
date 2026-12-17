package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbol24: ImageVector
    get() {
        if (_NumberSymbol24 != null) {
            return _NumberSymbol24!!
        }
        _NumberSymbol24 = ImageVector.Builder(
            name = "NumberSymbol24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.98f, 3.16f)
                arcToRelative(1f, 1f, 0f, false, false, -1.97f, -0.32f)
                lineTo(8.15f, 8f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.82f)
                lineToRelative(-0.67f, 4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.82f)
                lineTo(6f, 20.84f)
                arcToRelative(1f, 1f, 0f, true, false, 1.97f, 0.32f)
                lineTo(8.84f, 16f)
                horizontalLineToRelative(4.98f)
                lineToRelative(-0.8f, 4.84f)
                arcToRelative(1f, 1f, 0f, true, false, 1.97f, 0.32f)
                lineToRelative(0.86f, -5.17f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-3.82f)
                lineToRelative(0.67f, -4f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-3.82f)
                lineToRelative(0.8f, -4.83f)
                arcToRelative(1f, 1f, 0f, true, false, -1.97f, -0.32f)
                lineToRelative(-0.86f, 5.15f)
                horizontalLineToRelative(-4.97f)
                lineToRelative(0.8f, -4.83f)
                close()
                moveTo(9.85f, 10f)
                horizontalLineToRelative(4.97f)
                lineToRelative(-0.67f, 4f)
                horizontalLineTo(9.18f)
                lineToRelative(0.67f, -4f)
                close()
            }
        }.build()
        return _NumberSymbol24!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol24: ImageVector? = null
