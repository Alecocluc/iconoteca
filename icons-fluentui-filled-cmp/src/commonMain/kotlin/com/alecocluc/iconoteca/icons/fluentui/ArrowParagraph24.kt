package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowParagraph24: ImageVector
    get() {
        if (_ArrowParagraph24 != null) {
            return _ArrowParagraph24!!
        }
        _ArrowParagraph24 = ImageVector.Builder(
            name = "ArrowParagraph24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-4.59f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.4f)
                lineTo(14.4f, 8f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(7.3f, 11.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineTo(9.58f, 15f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.59f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(4f, -4f)
                arcTo(1f, 1f, 0f, false, false, 13f, 16f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, -0.71f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                close()
            }
        }.build()
        return _ArrowParagraph24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowParagraph24: ImageVector? = null
