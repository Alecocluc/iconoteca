package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReOrderVertical16: ImageVector
    get() {
        if (_ReOrderVertical16 != null) {
            return _ReOrderVertical16!!
        }
        _ReOrderVertical16 = ImageVector.Builder(
            name = "ReOrderVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 13.5f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.09f)
                verticalLineTo(13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineToRelative(-0.09f)
                close()
                moveToRelative(-3f, 0f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.09f)
                verticalLineTo(13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineToRelative(-0.09f)
                close()
            }
        }.build()
        return _ReOrderVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _ReOrderVertical16: ImageVector? = null
