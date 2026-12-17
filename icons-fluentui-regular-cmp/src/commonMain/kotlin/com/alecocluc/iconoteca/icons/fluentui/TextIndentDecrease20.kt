package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextIndentDecrease20: ImageVector
    get() {
        if (_TextIndentDecrease20 != null) {
            return _TextIndentDecrease20!!
        }
        _TextIndentDecrease20 = ImageVector.Builder(
            name = "TextIndentDecrease20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(3.56f, 7.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(3.22f, 9.5f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.42f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(6.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(6f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextIndentDecrease20!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentDecrease20: ImageVector? = null
