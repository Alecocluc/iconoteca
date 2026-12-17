package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Battery032: ImageVector
    get() {
        if (_Battery032 != null) {
            return _Battery032!!
        }
        _Battery032 = ImageVector.Builder(
            name = "Battery032",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 12.5f)
                verticalLineToRelative(7f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(28f)
                verticalLineToRelative(-0.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 23.5f, 8f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _Battery032!!
    }

@Suppress("ObjectPropertyName")
private var _Battery032: ImageVector? = null
