package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ExpandUpLeft32: ImageVector
    get() {
        if (_ExpandUpLeft32 != null) {
            return _ExpandUpLeft32!!
        }
        _ExpandUpLeft32 = ImageVector.Builder(
            name = "ExpandUpLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(7.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(6.42f, 5f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(13f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(16f)
                verticalLineToRelative(-7.23f)
                arcTo(3.77f, 3.77f, 0f, false, true, 19.77f, 16f)
                horizontalLineTo(27f)
                verticalLineTo(7.5f)
                close()
                moveTo(27f, 18f)
                horizontalLineToRelative(-7.23f)
                curveToRelative(-0.98f, 0f, -1.77f, 0.8f, -1.77f, 1.77f)
                verticalLineTo(27f)
                horizontalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _ExpandUpLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandUpLeft32: ImageVector? = null
