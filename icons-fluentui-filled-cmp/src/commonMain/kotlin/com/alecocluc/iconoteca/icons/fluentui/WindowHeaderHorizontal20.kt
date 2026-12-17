package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowHeaderHorizontal20: ImageVector
    get() {
        if (_WindowHeaderHorizontal20 != null) {
            return _WindowHeaderHorizontal20!!
        }
        _WindowHeaderHorizontal20 = ImageVector.Builder(
            name = "WindowHeaderHorizontal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(4.5f, 7f)
                verticalLineToRelative(7.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _WindowHeaderHorizontal20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowHeaderHorizontal20: ImageVector? = null
