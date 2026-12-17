package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EqualCircle20: ImageVector
    get() {
        if (_EqualCircle20 != null) {
            return _EqualCircle20!!
        }
        _EqualCircle20 = ImageVector.Builder(
            name = "EqualCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(4.5f, -2f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveToRelative(-8f, -7f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
            }
        }.build()
        return _EqualCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _EqualCircle20: ImageVector? = null
