package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraphDirectionLeft16: ImageVector
    get() {
        if (_TextParagraphDirectionLeft16 != null) {
            return _TextParagraphDirectionLeft16!!
        }
        _TextParagraphDirectionLeft16 = ImageVector.Builder(
            name = "TextParagraphDirectionLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                close()
                moveToRelative(2f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(3.85f, 6.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(2.71f, 8f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TextParagraphDirectionLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraphDirectionLeft16: ImageVector? = null
