package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownLeft16: ImageVector
    get() {
        if (_ArrowDownLeft16 != null) {
            return _ArrowDownLeft16!!
        }
        _ArrowDownLeft16 = ImageVector.Builder(
            name = "ArrowDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4.8f)
                lineTo(13.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(3.71f, 13f)
                horizontalLineTo(8.5f)
                close()
            }
        }.build()
        return _ArrowDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft16: ImageVector? = null
