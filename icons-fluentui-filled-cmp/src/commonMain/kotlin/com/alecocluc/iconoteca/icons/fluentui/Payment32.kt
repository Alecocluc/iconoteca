package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Payment32: ImageVector
    get() {
        if (_Payment32 != null) {
            return _Payment32!!
        }
        _Payment32 = ImageVector.Builder(
            name = "Payment32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(28f)
                verticalLineTo(9.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(2f, 22.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                close()
                moveTo(21f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Payment32!!
    }

@Suppress("ObjectPropertyName")
private var _Payment32: ImageVector? = null
