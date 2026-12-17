package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraphDirectionLeft20: ImageVector
    get() {
        if (_TextParagraphDirectionLeft20 != null) {
            return _TextParagraphDirectionLeft20!!
        }
        _TextParagraphDirectionLeft20 = ImageVector.Builder(
            name = "TextParagraphDirectionLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                horizontalLineTo(13f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(13f, 4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                horizontalLineTo(13f)
                close()
                moveTo(5.85f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.21f, 10f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _TextParagraphDirectionLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraphDirectionLeft20: ImageVector? = null
