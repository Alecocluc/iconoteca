package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicRecord20: ImageVector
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
                moveTo(9f, 13f)
                horizontalLineToRelative(0.2f)
                curveToRelative(0.12f, -0.4f, 0.27f, -0.76f, 0.46f, -1.11f)
                arcTo(2f, 2f, 0f, false, true, 7f, 10f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.1f, 0f, 0.18f, -0.02f, 0.27f)
                curveToRelative(0.31f, -0.26f, 0.66f, -0.48f, 1.02f, -0.67f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
                moveToRelative(-4.5f, -3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9f, 14.5f)
                curveToRelative(0f, 0.82f, 0.18f, 1.6f, 0.5f, 2.3f)
                verticalLineToRelative(0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.02f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5f, -5.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(17f, 14.5f)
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
