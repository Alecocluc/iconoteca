package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cursor20: ImageVector
    get() {
        if (_Cursor20 != null) {
            return _Cursor20!!
        }
        _Cursor20 = ImageVector.Builder(
            name = "Cursor20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3.06f)
                arcToRelative(1f, 1f, 0f, false, true, 1.64f, -0.77f)
                lineToRelative(11f, 9.06f)
                arcToRelative(1f, 1f, 0f, false, true, -0.63f, 1.77f)
                horizontalLineToRelative(-5.6f)
                curveToRelative(-0.43f, 0f, -0.85f, 0.19f, -1.13f, 0.52f)
                lineTo(6.76f, 17.7f)
                arcTo(1f, 1f, 0f, false, true, 5f, 17.06f)
                verticalLineToRelative(-14f)
                close()
                moveToRelative(12f, 9.06f)
                lineTo(6f, 3.06f)
                verticalLineToRelative(14f)
                lineToRelative(3.52f, -4.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.9f, -0.86f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _Cursor20!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor20: ImageVector? = null
