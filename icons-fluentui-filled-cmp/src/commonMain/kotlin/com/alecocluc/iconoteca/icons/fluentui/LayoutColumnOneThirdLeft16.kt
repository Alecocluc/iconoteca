package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnOneThirdLeft16: ImageVector
    get() {
        if (_LayoutColumnOneThirdLeft16 != null) {
            return _LayoutColumnOneThirdLeft16!!
        }
        _LayoutColumnOneThirdLeft16 = ImageVector.Builder(
            name = "LayoutColumnOneThirdLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 14f)
                horizontalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(12f)
                close()
                moveTo(5f, 2f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineTo(2f)
                close()
            }
        }.build()
        return _LayoutColumnOneThirdLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnOneThirdLeft16: ImageVector? = null
