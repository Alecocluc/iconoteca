package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backpack16: ImageVector
    get() {
        if (_Backpack16 != null) {
            return _Backpack16!!
        }
        _Backpack16 = ImageVector.Builder(
            name = "Backpack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveTo(6f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2f, -7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.42f)
                arcTo(5f, 5f, 0f, false, false, 3f, 8f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 15f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, false, -3f, -4.58f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(4f, 9f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-6f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 12.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(8f, 3f)
                curveToRelative(-0.34f, 0f, -0.68f, 0.03f, -1f, 0.1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(0.1f)
                curveToRelative(-0.32f, -0.07f, -0.66f, -0.1f, -1f, -0.1f)
                close()
            }
        }.build()
        return _Backpack16!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack16: ImageVector? = null
