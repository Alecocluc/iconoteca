package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideTextMultiple16: ImageVector
    get() {
        if (_SlideTextMultiple16 != null) {
            return _SlideTextMultiple16!!
        }
        _SlideTextMultiple16 = ImageVector.Builder(
            name = "SlideTextMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 2f)
                horizontalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(3f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(4f, 8.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(6.5f, 4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14f, 9.5f)
                verticalLineTo(3.67f)
                curveToRelative(0.63f, 0.77f, 1f, 1.76f, 1f, 2.83f)
                verticalLineToRelative(3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -2.83f, -1f)
                horizontalLineToRelative(6.83f)
                close()
            }
        }.build()
        return _SlideTextMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextMultiple16: ImageVector? = null
