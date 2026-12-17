package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cursor32: ImageVector
    get() {
        if (_Cursor32 != null) {
            return _Cursor32!!
        }
        _Cursor32 = ImageVector.Builder(
            name = "Cursor32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.4f, 2.32f)
                arcTo(1.48f, 1.48f, 0f, false, false, 7f, 3.49f)
                verticalLineTo(28.4f)
                arcToRelative(1.59f, 1.59f, 0f, false, false, 2.87f, 0.94f)
                lineToRelative(6.23f, -8.52f)
                arcTo(2f, 2f, 0f, false, true, 17.7f, 20f)
                horizontalLineToRelative(9.7f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 0.97f, -2.84f)
                lineTo(9.4f, 2.32f)
                close()
            }
        }.build()
        return _Cursor32!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor32: ImageVector? = null
