package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flag32: ImageVector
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
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, 1.6f)
                lineTo(23.25f, 12f)
                lineToRelative(5.55f, 7.4f)
                arcTo(1f, 1f, 0f, false, true, 28f, 21f)
                horizontalLineTo(7f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4.5f)
                close()
                moveTo(7f, 19f)
                horizontalLineToRelative(19f)
                lineToRelative(-4.8f, -6.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.2f)
                lineTo(26f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _Flag32!!
    }

@Suppress("ObjectPropertyName")
private var _Flag32: ImageVector? = null
