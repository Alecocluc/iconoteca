package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTransition20: ImageVector
    get() {
        if (_SlideTransition20 != null) {
            return _SlideTransition20!!
        }
        _SlideTransition20 = ImageVector.Builder(
            name = "SlideTransition20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 13.25f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(12f, 5f)
                verticalLineToRelative(10f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1f, 10f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-5f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                close()
                moveTo(5f, 5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-0.25f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineToRelative(-6.5f)
                curveTo(3f, 5.78f, 3.78f, 5f, 4.75f, 5f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _SlideTransition20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTransition20: ImageVector? = null
