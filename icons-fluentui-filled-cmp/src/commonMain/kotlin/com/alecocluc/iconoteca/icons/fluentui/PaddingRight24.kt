package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaddingRight24: ImageVector
    get() {
        if (_PaddingRight24 != null) {
            return _PaddingRight24!!
        }
        _PaddingRight24 = ImageVector.Builder(
            name = "PaddingRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(18f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.75f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, 5.25f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-2.3f, -3.54f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineTo(15.58f, 11f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9.59f)
                lineToRelative(-3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(5f, -5f)
                close()
            }
        }.build()
        return _PaddingRight24!!
    }

@Suppress("ObjectPropertyName")
private var _PaddingRight24: ImageVector? = null
