package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MathSymbols28: ImageVector
    get() {
        if (_MathSymbols28 != null) {
            return _MathSymbols28!!
        }
        _MathSymbols28 = ImageVector.Builder(
            name = "MathSymbols28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.5f)
                verticalLineTo(2.5f)
                close()
                moveTo(16f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(4.75f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(1.5f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(2.29f, 15.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(3.79f, 3.79f)
                lineToRelative(3.8f, -3.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineTo(8.92f, 20.5f)
                lineToRelative(3.8f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(7.5f, 21.92f)
                lineToRelative(-3.8f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(3.79f, -3.79f)
                lineToRelative(-3.8f, -3.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _MathSymbols28!!
    }

@Suppress("ObjectPropertyName")
private var _MathSymbols28: ImageVector? = null
