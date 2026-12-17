package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Options20: ImageVector
    get() {
        if (_Options20 != null) {
            return _Options20!!
        }
        _Options20 = ImageVector.Builder(
            name = "Options20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.95f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.9f, 0f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.9f, 0f)
                horizontalLineToRelative(2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.55f)
                close()
                moveTo(12.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(-2.55f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.9f, 0f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.9f, 0f)
                horizontalLineToRelative(7.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9.95f)
                close()
                moveTo(7.5f, 16f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _Options20!!
    }

@Suppress("ObjectPropertyName")
private var _Options20: ImageVector? = null
