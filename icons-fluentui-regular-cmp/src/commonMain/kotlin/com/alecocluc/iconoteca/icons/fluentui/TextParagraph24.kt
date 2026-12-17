package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextParagraph24: ImageVector
    get() {
        if (_TextParagraph24 != null) {
            return _TextParagraph24!!
        }
        _TextParagraph24 = ImageVector.Builder(
            name = "TextParagraph24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 8f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, 8.5f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, -5.5f)
                close()
                moveTo(2.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.55f)
                curveToRelative(0.08f, -0.53f, 0.23f, -1.03f, 0.46f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(9.28f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.67f)
                arcToRelative(5.28f, 5.28f, 0f, false, true, -1.4f, -1.5f)
                close()
            }
        }.build()
        return _TextParagraph24!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraph24: ImageVector? = null
