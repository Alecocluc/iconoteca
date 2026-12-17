package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextParagraph16: ImageVector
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
                moveTo(2f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(10f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(7.5f)
                close()
                moveTo(2.5f, 6f)
                horizontalLineToRelative(5.04f)
                curveToRelative(-0.18f, 0.31f, -0.32f, 0.65f, -0.41f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(5.04f, 4f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.41f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.04f)
                close()
            }
        }.build()
        return _TextParagraph16!!
    }

@Suppress("ObjectPropertyName")
private var _TextParagraph16: ImageVector? = null
