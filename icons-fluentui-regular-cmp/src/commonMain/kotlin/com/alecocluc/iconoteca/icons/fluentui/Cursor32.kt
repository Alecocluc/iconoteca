package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cursor32: ImageVector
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
                moveTo(9f, 4.55f)
                verticalLineToRelative(22.6f)
                lineToRelative(5.48f, -7.5f)
                arcTo(4f, 4f, 0f, false, true, 17.71f, 18f)
                horizontalLineToRelative(8.5f)
                lineTo(9f, 4.55f)
                close()
                moveTo(7f, 3.5f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 2.4f, -1.17f)
                lineToRelative(18.98f, 14.84f)
                arcTo(1.6f, 1.6f, 0f, false, true, 27.4f, 20f)
                horizontalLineToRelative(-9.69f)
                arcToRelative(2f, 2f, 0f, false, false, -1.61f, 0.83f)
                lineToRelative(-6.23f, 8.52f)
                curveToRelative(-0.9f, 1.24f, -2.87f, 0.6f, -2.87f, -0.94f)
                verticalLineTo(3.49f)
                close()
            }
        }.build()
        return _Cursor32!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor32: ImageVector? = null
