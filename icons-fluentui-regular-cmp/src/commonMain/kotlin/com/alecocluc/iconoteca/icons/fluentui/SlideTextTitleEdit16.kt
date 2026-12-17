package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTextTitleEdit16: ImageVector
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
                curveToRelative(-0.32f, -0.1f, -0.66f, -0.14f, -1f, -0.13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3.48f)
                lineToRelative(-0.05f, 0.16f)
                lineToRelative(-0.2f, 0.84f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(10.68f, 1.27f)
                lineTo(9.94f, 8f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(6f)
                curveToRelative(0.26f, 0f, 0.5f, 0.1f, 0.68f, 0.27f)
                close()
                moveToRelative(-3.7f, 5.1f)
                lineToRelative(4.83f, -4.82f)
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
