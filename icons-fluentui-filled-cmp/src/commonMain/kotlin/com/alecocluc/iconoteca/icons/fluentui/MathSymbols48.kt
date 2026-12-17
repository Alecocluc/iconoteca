package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MathSymbols48: ImageVector
    get() {
        if (_MathSymbols48 != null) {
            return _MathSymbols48!!
        }
        _MathSymbols48 = ImageVector.Builder(
            name = "MathSymbols48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(14f)
                verticalLineToRelative(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineTo(11f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(16f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(14f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                horizontalLineToRelative(-14f)
                close()
                moveTo(27f, 35.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                close()
                moveToRelative(8.5f, -3.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(4.19f, 27.19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(6.19f, 6.19f)
                lineToRelative(6.19f, -6.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 2.13f)
                lineToRelative(-6.19f, 6.19f)
                lineToRelative(6.2f, 6.19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.13f, 2.12f)
                lineToRelative(-6.19f, -6.19f)
                lineToRelative(-6.19f, 6.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.13f)
                lineToRelative(6.19f, -6.19f)
                lineToRelative(-6.2f, -6.19f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                close()
            }
        }.build()
        return _MathSymbols48!!
    }

@Suppress("ObjectPropertyName")
private var _MathSymbols48: ImageVector? = null
