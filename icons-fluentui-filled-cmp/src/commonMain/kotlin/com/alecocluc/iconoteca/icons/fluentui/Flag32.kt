package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flag32: ImageVector
    get() {
        if (_Flag32 != null) {
            return _Flag32!!
        }
        _Flag32 = ImageVector.Builder(
            name = "Flag32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, -1.6f)
                lineTo(23.25f, 12f)
                lineToRelative(5.55f, -7.4f)
                arcTo(1f, 1f, 0f, false, false, 28f, 3f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _Flag32!!
    }

@Suppress("ObjectPropertyName")
private var _Flag32: ImageVector? = null
