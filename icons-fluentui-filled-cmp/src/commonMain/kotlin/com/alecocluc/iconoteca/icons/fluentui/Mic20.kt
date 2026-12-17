package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mic20: ImageVector
    get() {
        if (_Mic20 != null) {
            return _Mic20!!
        }
        _Mic20 = ImageVector.Builder(
            name = "Mic20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5f, 5.48f)
                verticalLineToRelative(2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.02f)
                curveToRelative(2.8f, -0.26f, 5f, -2.61f, 5f, -5.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                close()
                moveToRelative(7.5f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Mic20!!
    }

@Suppress("ObjectPropertyName")
private var _Mic20: ImageVector? = null
