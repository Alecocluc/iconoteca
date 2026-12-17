package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionHorizontalLeft16: ImageVector
    get() {
        if (_TextDirectionHorizontalLeft16 != null) {
            return _TextDirectionHorizontalLeft16!!
        }
        _TextDirectionHorizontalLeft16 = ImageVector.Builder(
            name = "TextDirectionHorizontalLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.15f, 9.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(3.71f, 11f)
                horizontalLineToRelative(9.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                close()
                moveTo(11f, 2f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(2.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.36f)
                lineTo(12.2f, 7f)
                horizontalLineTo(9.8f)
                lineToRelative(-0.83f, 2.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(2.5f, -6.5f)
                lineToRelative(0.04f, -0.07f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11f, 2f)
                close()
                moveTo(4.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(3.71f, 5f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                close()
                moveTo(10.19f, 6f)
                horizontalLineToRelative(1.62f)
                lineTo(11f, 3.9f)
                lineTo(10.19f, 6f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalLeft16: ImageVector? = null
