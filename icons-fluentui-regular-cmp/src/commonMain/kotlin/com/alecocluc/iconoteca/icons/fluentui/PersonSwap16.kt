package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSwap16: ImageVector
    get() {
        if (_PersonSwap16 != null) {
            return _PersonSwap16!!
        }
        _PersonSwap16 = ImageVector.Builder(
            name = "PersonSwap16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 4.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                close()
                moveToRelative(-4.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveToRelative(0.8f, 8.67f)
                lineToRelative(1.08f, 1.08f)
                horizontalLineTo(8f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.24f, 0.2f)
                lineToRelative(-0.8f, 0.8f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.25f, 1.08f, 2.6f, 3.05f, 2.92f)
                close()
                moveToRelative(0.1f, -1.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(8.72f, 11f)
                horizontalLineToRelative(4.58f)
                lineToRelative(-1.14f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2f, 1.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(13.29f, 12f)
                horizontalLineTo(8.71f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _PersonSwap16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSwap16: ImageVector? = null
