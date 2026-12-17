package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Edit32: ImageVector
    get() {
        if (_Edit32 != null) {
            return _Edit32!!
        }
        _Edit32 = ImageVector.Builder(
            name = "Edit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.65f, 3.43f)
                arcToRelative(4.89f, 4.89f, 0f, true, true, 6.91f, 6.92f)
                lineToRelative(-0.9f, 0.9f)
                lineToRelative(-6.91f, -6.91f)
                lineToRelative(0.9f, -0.9f)
                close()
                moveToRelative(-2.31f, 2.32f)
                lineTo(4.36f, 20.73f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, -1f, 1.84f)
                lineToRelative(-1.34f, 6.22f)
                arcToRelative(1f, 1f, 0f, false, false, 1.19f, 1.19f)
                lineToRelative(6.22f, -1.34f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, 1.84f, -1f)
                lineToRelative(14.98f, -14.98f)
                lineToRelative(-6.91f, -6.91f)
                close()
            }
        }.build()
        return _Edit32!!
    }

@Suppress("ObjectPropertyName")
private var _Edit32: ImageVector? = null
