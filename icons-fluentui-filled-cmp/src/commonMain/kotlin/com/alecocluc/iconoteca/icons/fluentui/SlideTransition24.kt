package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideTransition24: ImageVector
    get() {
        if (_SlideTransition24 != null) {
            return _SlideTransition24!!
        }
        _SlideTransition24 = ImageVector.Builder(
            name = "SlideTransition24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 20f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(6.5f, 5.5f)
                verticalLineToRelative(13f)
                horizontalLineTo(5f)
                verticalLineToRelative(-13f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(4f, 13f)
                horizontalLineTo(9f)
                verticalLineToRelative(-13f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineTo(14f)
                verticalLineToRelative(-13f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(13f)
                close()
            }
        }.build()
        return _SlideTransition24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTransition24: ImageVector? = null
