package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideAdd28: ImageVector
    get() {
        if (_SlideAdd28 != null) {
            return _SlideAdd28!!
        }
        _SlideAdd28 = ImageVector.Builder(
            name = "SlideAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(8.12f)
                arcTo(7.5f, 7.5f, 0f, false, true, 26f, 15.4f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.24f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _SlideAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _SlideAdd28: ImageVector? = null
