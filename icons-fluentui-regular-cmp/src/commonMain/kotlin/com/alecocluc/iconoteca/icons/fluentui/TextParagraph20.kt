package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraph20: ImageVector
    get() {
        if (_TextParagraph20 != null) {
            return _TextParagraph20!!
        }
        _TextParagraph20 = ImageVector.Builder(
            name = "TextParagraph20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(0.5f, 6f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(14f)
                close()
                moveTo(2.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(6.76f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.53f)
                curveToRelative(0.04f, -0.35f, 0.11f, -0.68f, 0.23f, -1f)
                close()
                moveToRelative(0.5f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(8.17f)
                arcToRelative(4.53f, 4.53f, 0f, false, true, -0.91f, -1f)
                close()
            }
        }.build()
        return _TextParagraph20!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraph20: ImageVector? = null
