package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractParentheses48: ImageVector
    get() {
        if (_SubtractParentheses48 != null) {
            return _SubtractParentheses48!!
        }
        _SubtractParentheses48 = ImageVector.Builder(
            name = "SubtractParentheses48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 10f)
                arcTo(1.25f, 1.25f, 0f, true, false, 12f, 8f)
                arcToRelative(19.97f, 19.97f, 0f, false, false, 0f, 32f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.5f, -2f)
                arcToRelative(17.47f, 17.47f, 0f, false, true, 0f, -28f)
                close()
                moveTo(36f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.5f, 2f)
                arcToRelative(17.47f, 17.47f, 0f, false, true, 0f, 28f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.5f, 2f)
                arcToRelative(19.97f, 19.97f, 0f, false, false, 0f, -32f)
                close()
                moveTo(15.25f, 22.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-17.5f)
                close()
            }
        }.build()
        return _SubtractParentheses48!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses48: ImageVector? = null
