package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownLeft20: ImageVector
    get() {
        if (_ArrowDownLeft20 != null) {
            return _ArrowDownLeft20!!
        }
        _ArrowDownLeft20 = ImageVector.Builder(
            name = "ArrowDownLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(6.8f)
                lineTo(16.15f, 3.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(4.71f, 16f)
                horizontalLineToRelative(6.79f)
                close()
            }
        }.build()
        return _ArrowDownLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft20: ImageVector? = null
