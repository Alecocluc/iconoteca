package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpRight24: ImageVector
    get() {
        if (_ArrowUpRight24 != null) {
            return _ArrowUpRight24!!
        }
        _ArrowUpRight24 = ImageVector.Builder(
            name = "ArrowUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.67f)
                lineTo(3.22f, 19.7f)
                arcToRelative(0.76f, 0.76f, 0f, true, false, 1.08f, 1.08f)
                lineToRelative(15.2f, -15.2f)
                verticalLineToRelative(7.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _ArrowUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight24: ImageVector? = null
