package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicRecord20: ImageVector
    get() {
        if (_MicRecord20 != null) {
            return _MicRecord20!!
        }
        _MicRecord20 = ImageVector.Builder(
            name = "MicRecord20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5f, 5.48f)
                verticalLineToRelative(2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.7f)
                curveToRelative(-0.32f, -0.7f, -0.5f, -1.48f, -0.5f, -2.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 10f)
                close()
                moveTo(12f, 5f)
                verticalLineToRelative(4.6f)
                arcTo(5.51f, 5.51f, 0f, false, false, 9.2f, 13f)
                arcTo(3.02f, 3.02f, 0f, false, true, 6f, 10f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(5f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -7f, 0f)
                close()
            }
        }.build()
        return _MicRecord20!!
    }

@Suppress("ObjectPropertyName")
private var _MicRecord20: ImageVector? = null
