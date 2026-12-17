package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextParagraph24: ImageVector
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
                moveTo(12.25f, 12.25f)
                curveTo(12.25f, 9.9f, 14.15f, 8f, 16.5f, 8f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.25f, -4.25f)
                close()
                moveTo(2f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 5.75f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9f)
                curveToRelative(-0.22f, 0.47f, -0.37f, 0.97f, -0.45f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(2.75f, 15f)
                horizontalLineToRelative(9.28f)
                curveToRelative(0.36f, 0.59f, 0.83f, 1.1f, 1.39f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _TextParagraph24!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraph24: ImageVector? = null
