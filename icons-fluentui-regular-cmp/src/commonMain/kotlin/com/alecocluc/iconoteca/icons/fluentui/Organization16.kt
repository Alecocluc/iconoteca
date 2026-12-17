package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Organization16: ImageVector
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
                moveTo(8f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.5f, 4.95f)
                verticalLineTo(7f)
                horizontalLineTo(5.37f)
                curveTo(4.6f, 7f, 4f, 7.61f, 4f, 8.37f)
                verticalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(8.37f)
                curveToRelative(0f, -0.2f, 0.16f, -0.37f, 0.37f, -0.37f)
                horizontalLineToRelative(5.26f)
                curveToRelative(0.2f, 0f, 0.37f, 0.16f, 0.37f, 0.37f)
                verticalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(8.37f)
                curveTo(12f, 7.6f, 11.39f, 7f, 10.63f, 7f)
                horizontalLineTo(8.5f)
                verticalLineTo(5.95f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 1f)
                close()
                moveTo(6.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(-3.5f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(8.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Organization16!!
    }

@Suppress("ObjectPropertyName")
private var _Organization16: ImageVector? = null
