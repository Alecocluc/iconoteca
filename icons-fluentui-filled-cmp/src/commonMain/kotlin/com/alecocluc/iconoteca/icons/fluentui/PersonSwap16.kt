package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSwap16: ImageVector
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
                moveToRelative(6.44f, 12.56f)
                lineToRelative(1.7f, 1.69f)
                horizontalLineTo(8f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.23f, 0.19f)
                lineToRelative(-2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                close()
                moveTo(8f, 1.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveTo(8.71f, 12f)
                horizontalLineToRelative(4.58f)
                lineToRelative(-1.14f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -1.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(13.29f, 11f)
                horizontalLineTo(8.71f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.72f, 12f)
                close()
            }
        }.build()
        return _PersonSwap16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSwap16: ImageVector? = null
