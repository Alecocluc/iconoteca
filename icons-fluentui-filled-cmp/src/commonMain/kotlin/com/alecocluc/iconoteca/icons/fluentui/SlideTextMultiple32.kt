package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideTextMultiple32: ImageVector
    get() {
        if (_SlideTextMultiple32 != null) {
            return _SlideTextMultiple32!!
        }
        _SlideTextMultiple32 = ImageVector.Builder(
            name = "SlideTextMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 21.5f, 4f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(8f, 9f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(-1f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(21f, 3f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(7.1f)
                curveToRelative(1.26f, 1.24f, 3f, 2f, 4.9f, 2f)
                horizontalLineToRelative(11f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, -7f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.9f, -0.76f, -3.64f, -2f, -4.9f)
                verticalLineTo(21f)
                close()
            }
        }.build()
        return _SlideTextMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextMultiple32: ImageVector? = null
