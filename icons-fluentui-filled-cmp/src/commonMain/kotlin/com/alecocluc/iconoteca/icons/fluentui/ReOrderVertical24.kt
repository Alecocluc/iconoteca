package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReOrderVertical24: ImageVector
    get() {
        if (_ReOrderVertical24 != null) {
            return _ReOrderVertical24!!
        }
        _ReOrderVertical24 = ImageVector.Builder(
            name = "ReOrderVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 21f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(21f)
                close()
                moveToRelative(-4f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(21f)
                close()
            }
        }.build()
        return _ReOrderVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _ReOrderVertical24: ImageVector? = null
