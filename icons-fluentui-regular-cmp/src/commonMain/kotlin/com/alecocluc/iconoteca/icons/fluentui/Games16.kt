package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Games16: ImageVector
    get() {
        if (_Games16 != null) {
            return _Games16!!
        }
        _Games16 = ImageVector.Builder(
            name = "Games16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 7.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(11f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(1f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                horizontalLineToRelative(-5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 1f, 7.5f)
                close()
                moveTo(5.5f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Games16!!
    }

@Suppress("ObjectPropertyName")
private var _Games16: ImageVector? = null
