package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraphDirectionRight24: ImageVector
    get() {
        if (_TextParagraphDirectionRight24 != null) {
            return _TextParagraphDirectionRight24!!
        }
        _TextParagraphDirectionRight24 = ImageVector.Builder(
            name = "TextParagraphDirectionRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 13.5f, 3f)
                horizontalLineToRelative(6.55f)
                curveToRelative(0.52f, 0f, 0.95f, 0.34f, 0.95f, 0.75f)
                curveToRelative(0f, 0.38f, -0.36f, 0.7f, -0.83f, 0.74f)
                lineToRelative(-0.12f, 0.01f)
                horizontalLineToRelative(-0.55f)
                verticalLineToRelative(16.7f)
                curveToRelative(0f, 0.45f, -0.34f, 0.8f, -0.75f, 0.8f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.75f, -0.8f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(16.7f)
                curveToRelative(0f, 0.45f, -0.34f, 0.8f, -0.75f, 0.8f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.75f, -0.8f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 8f, 8.5f)
                close()
                moveToRelative(7f, -4f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(15f)
                verticalLineToRelative(-8f)
                close()
                moveTo(4.08f, 14.86f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, -0.9f, -0.99f)
                lineTo(4.9f, 12f)
                lineToRelative(-1.72f, -1.87f)
                lineToRelative(-0.06f, -0.08f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, 1.03f, -0.84f)
                lineToRelative(2.15f, 2.33f)
                lineToRelative(0.06f, 0.08f)
                curveToRelative(0.18f, 0.26f, 0.16f, 0.6f, -0.06f, 0.84f)
                lineToRelative(-2.15f, 2.33f)
                lineToRelative(-0.07f, 0.07f)
                close()
            }
        }.build()
        return _TextParagraphDirectionRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraphDirectionRight24: ImageVector? = null
