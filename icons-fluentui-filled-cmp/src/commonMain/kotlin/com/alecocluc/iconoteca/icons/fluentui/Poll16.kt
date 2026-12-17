package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Poll16: ImageVector
    get() {
        if (_Poll16 != null) {
            return _Poll16!!
        }
        _Poll16 = ImageVector.Builder(
            name = "Poll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(3f)
                close()
                moveTo(1f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(10f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Poll16!!
    }

@Suppress("ObjectPropertyName")
private var _Poll16: ImageVector? = null
