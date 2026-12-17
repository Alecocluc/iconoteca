package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MathSymbols24: ImageVector
    get() {
        if (_MathSymbols24 != null) {
            return _MathSymbols24!!
        }
        _MathSymbols24 = ImageVector.Builder(
            name = "MathSymbols24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(5f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(14f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-1f, 12.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(4.5f, -2f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(1.25f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(2.29f, 13.29f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(2.79f, 2.8f)
                lineToRelative(2.8f, -2.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineTo(7.92f, 17.5f)
                lineToRelative(2.8f, 2.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(6.5f, 18.92f)
                lineToRelative(-2.8f, 2.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(2.79f, -2.79f)
                lineToRelative(-2.8f, -2.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _MathSymbols24!!
    }

@Suppress("ObjectPropertyName")
private var _MathSymbols24: ImageVector? = null
