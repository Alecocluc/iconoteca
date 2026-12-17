package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Payment20: ImageVector
    get() {
        if (_Payment20 != null) {
            return _Payment20!!
        }
        _Payment20 = ImageVector.Builder(
            name = "Payment20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(16f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(18f, 9f)
                horizontalLineTo(2f)
                verticalLineToRelative(4.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 13.25f)
                verticalLineTo(9f)
                close()
                moveToRelative(-4.5f, 4f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Payment20!!
    }

@Suppress("ObjectPropertyName")
private var _Payment20: ImageVector? = null
