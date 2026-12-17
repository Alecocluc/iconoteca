package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSwap20: ImageVector
    get() {
        if (_PersonSwap20 != null) {
            return _PersonSwap20!!
        }
        _PersonSwap20 = ImageVector.Builder(
            name = "PersonSwap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.29f, 0f, 0.57f, 0f, 0.85f, -0.03f)
                lineToRelative(-1.41f, -1.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.13f)
                lineToRelative(2f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12.9f, 14f)
                horizontalLineToRelative(1.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.65f, -1.98f)
                arcTo(2f, 2f, 0f, false, false, 14f, 11f)
                horizontalLineTo(4f)
                close()
                moveToRelative(7.85f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(10.71f, 15f)
                horizontalLineToRelative(5.58f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(16.29f, 16f)
                horizontalLineToRelative(-5.58f)
                lineToRelative(1.14f, 1.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
            }
        }.build()
        return _PersonSwap20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSwap20: ImageVector? = null
