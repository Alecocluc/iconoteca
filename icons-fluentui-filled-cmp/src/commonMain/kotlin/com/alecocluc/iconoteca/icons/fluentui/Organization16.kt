package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Organization16: ImageVector
    get() {
        if (_Organization16 != null) {
            return _Organization16!!
        }
        _Organization16 = ImageVector.Builder(
            name = "Organization16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3f, 2.45f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.13f)
                curveTo(11.4f, 7f, 12f, 7.61f, 12f, 8.37f)
                verticalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.37f)
                curveToRelative(0f, -0.2f, -0.16f, -0.37f, -0.37f, -0.37f)
                horizontalLineTo(5.37f)
                curveToRelative(-0.2f, 0f, -0.37f, 0.16f, -0.37f, 0.37f)
                verticalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.37f)
                curveTo(4f, 7.6f, 4.61f, 7f, 5.37f, 7f)
                horizontalLineTo(7.5f)
                verticalLineTo(5.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -2.45f)
                close()
            }
        }.build()
        return _Organization16!!
    }

@Suppress("ObjectPropertyName")
private var _Organization16: ImageVector? = null
