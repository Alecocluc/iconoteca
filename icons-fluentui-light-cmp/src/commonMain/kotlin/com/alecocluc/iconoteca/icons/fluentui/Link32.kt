package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Link32: ImageVector
    get() {
        if (_Link32 != null) {
            return _Link32!!
        }
        _Link32 = ImageVector.Builder(
            name = "Link32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 15.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8.5f, 9f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 2f, 15.5f)
                close()
                moveToRelative(28f, 0f)
                arcTo(6.5f, 6.5f, 0f, false, false, 23.5f, 9f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                close()
                moveTo(9.5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
            }
        }.build()
        return _Link32!!
    }

@Suppress("ObjectPropertyName")
private var _Link32: ImageVector? = null
