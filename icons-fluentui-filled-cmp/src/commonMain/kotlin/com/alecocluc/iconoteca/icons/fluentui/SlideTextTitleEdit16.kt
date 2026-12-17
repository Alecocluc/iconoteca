package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideTextTitleEdit16: ImageVector
    get() {
        if (_SlideTextTitleEdit16 != null) {
            return _SlideTextTitleEdit16!!
        }
        _SlideTextTitleEdit16 = ImageVector.Builder(
            name = "SlideTextTitleEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.13f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -2.9f, 0.71f)
                lineToRelative(-0.42f, 0.43f)
                arcTo(1f, 1f, 0f, false, false, 11f, 6f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(4.94f)
                lineToRelative(-2.67f, 2.67f)
                curveToRelative(-0.4f, 0.41f, -0.7f, 0.92f, -0.84f, 1.49f)
                lineToRelative(-0.2f, 0.84f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(6.98f, 6.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _SlideTextTitleEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextTitleEdit16: ImageVector? = null
