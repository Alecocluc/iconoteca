package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Timer32: ImageVector
    get() {
        if (_Timer32 != null) {
            return _Timer32!!
        }
        _Timer32 = ImageVector.Builder(
            name = "Timer32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(15f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-11f, -6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(8.3f, -5.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.4f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _Timer32!!
    }

@Suppress("ObjectPropertyName")
private var _Timer32: ImageVector? = null
