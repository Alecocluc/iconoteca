package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyCommand20: ImageVector
    get() {
        if (_KeyCommand20 != null) {
            return _KeyCommand20!!
        }
        _KeyCommand20 = ImageVector.Builder(
            name = "KeyCommand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4.5f)
                curveTo(6.44f, 4.5f, 7f, 5.06f, 7f, 5.75f)
                verticalLineTo(7f)
                horizontalLineTo(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveTo(8.5f, 7f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, true, false, 5.75f, 8.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 2.75f, 2.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 2.75f, -2.75f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -2.75f, -2.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                close()
                moveTo(13f, 7f)
                verticalLineTo(5.75f)
                arcTo(1.25f, 1.25f, 0f, true, true, 14.25f, 7f)
                horizontalLineTo(13f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(1.25f)
                arcTo(1.25f, 1.25f, 0f, true, true, 13f, 14.25f)
                verticalLineTo(13f)
                close()
                moveToRelative(-6f, 0f)
                verticalLineToRelative(1.25f)
                arcTo(1.25f, 1.25f, 0f, true, true, 5.75f, 13f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _KeyCommand20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyCommand20: ImageVector? = null
