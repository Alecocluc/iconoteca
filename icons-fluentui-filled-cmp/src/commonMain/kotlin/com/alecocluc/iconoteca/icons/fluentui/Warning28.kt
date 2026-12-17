package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Warning28: ImageVector
    get() {
        if (_Warning28 != null) {
            return _Warning28!!
        }
        _Warning28 = ImageVector.Builder(
            name = "Warning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.74f, 4.9f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 6.52f, 0f)
                lineToRelative(8.24f, 14.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.25f, 5.6f)
                horizontalLineTo(5.76f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.26f, -5.6f)
                lineToRelative(8.24f, -14.5f)
                close()
                moveTo(14f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(0f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6f)
                arcTo(0.75f, 0.75f, 0f, false, false, 14f, 9f)
                close()
            }
        }.build()
        return _Warning28!!
    }

@Suppress("ObjectPropertyName")
private var _Warning28: ImageVector? = null
