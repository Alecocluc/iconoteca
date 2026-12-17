package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader4LinesCaret16: ImageVector
    get() {
        if (_TextHeader4LinesCaret16 != null) {
            return _TextHeader4LinesCaret16!!
        }
        _TextHeader4LinesCaret16 = ImageVector.Builder(
            name = "TextHeader4LinesCaret16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(-13f, -8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(8.6f, 0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, 0.3f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                lineToRelative(0.1f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.98f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.8f)
                lineToRelative(3f, -4f)
                close()
                moveTo(14.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.85f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                lineToRelative(-1f, -1f)
                arcTo(0.5f, 0.5f, 0f, false, true, 12.5f, 4f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-6f, 2f)
                horizontalLineTo(10f)
                verticalLineTo(4f)
                lineTo(8.5f, 6f)
                close()
            }
        }.build()
        return _TextHeader4LinesCaret16!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader4LinesCaret16: ImageVector? = null
