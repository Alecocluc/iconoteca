package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraph16: ImageVector
    get() {
        if (_TextParagraph16 != null) {
            return _TextParagraph16!!
        }
        _TextParagraph16 = ImageVector.Builder(
            name = "TextParagraph16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(9f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveTo(10f, 6.27f)
                arcTo(2f, 2f, 0f, false, true, 11f, 6f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -1.73f)
                close()
                moveTo(7.54f, 6f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.63f)
                curveToRelative(0.09f, -0.35f, 0.23f, -0.69f, 0.4f, -1f)
                close()
                moveToRelative(-0.41f, 3f)
                curveToRelative(0.09f, 0.35f, 0.23f, 0.69f, 0.4f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.63f)
                close()
            }
        }.build()
        return _TextParagraph16!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraph16: ImageVector? = null
