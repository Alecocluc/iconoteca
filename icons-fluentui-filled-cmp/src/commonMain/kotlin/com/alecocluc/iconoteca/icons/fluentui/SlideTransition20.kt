package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideTransition20: ImageVector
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
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 16f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(6f, 5f)
                horizontalLineTo(5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineTo(8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _SlideTransition20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTransition20: ImageVector? = null
