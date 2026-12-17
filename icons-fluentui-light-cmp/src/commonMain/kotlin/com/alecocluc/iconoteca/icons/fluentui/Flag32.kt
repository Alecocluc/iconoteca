package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Flag32: ImageVector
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
                horizontalLineToRelative(22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.8f)
                lineTo(22.63f, 12f)
                lineToRelative(6.27f, 8.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                horizontalLineTo(6f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-24f)
                close()
                moveTo(6f, 20f)
                horizontalLineToRelative(21.49f)
                lineToRelative(-5.89f, -7.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.6f)
                lineTo(27.5f, 4f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _Flag32!!
    }

@Suppress("ObjectPropertyName")
private var _Flag32: ImageVector? = null
