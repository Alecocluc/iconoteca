package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cursor20: ImageVector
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
                moveTo(6.64f, 2.29f)
                arcTo(1f, 1f, 0f, false, false, 5f, 3.06f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1.76f, 0.65f)
                lineToRelative(3.52f, -4.07f)
                curveToRelative(0.28f, -0.33f, 0.7f, -0.52f, 1.13f, -0.52f)
                horizontalLineToRelative(5.6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.63f, -1.77f)
                lineToRelative(-11f, -9.06f)
                close()
            }
        }.build()
        return _Cursor20!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor20: ImageVector? = null
