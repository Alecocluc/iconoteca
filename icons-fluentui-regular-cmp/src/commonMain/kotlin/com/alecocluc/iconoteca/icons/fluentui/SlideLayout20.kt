package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideLayout20: ImageVector
    get() {
        if (_SlideLayout20 != null) {
            return _SlideLayout20!!
        }
        _SlideLayout20 = ImageVector.Builder(
            name = "SlideLayout20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 14f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 12.5f)
                verticalLineToRelative(-5f)
                curveTo(4f, 6.67f, 4.67f, 6f, 5.5f, 6f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(10f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(7f, 10f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(1f, 3f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveTo(2f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(4.5f, 5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _SlideLayout20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideLayout20: ImageVector? = null
