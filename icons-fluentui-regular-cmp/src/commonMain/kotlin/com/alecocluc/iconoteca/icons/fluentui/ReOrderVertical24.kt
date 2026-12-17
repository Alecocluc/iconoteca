package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReOrderVertical24: ImageVector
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
                moveTo(13.25f, 21.25f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-0.1f)
                close()
                moveToRelative(-4f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _ReOrderVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _ReOrderVertical24: ImageVector? = null
