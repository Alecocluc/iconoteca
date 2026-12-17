package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicProhibited20: ImageVector
    get() {
        if (_MicProhibited20 != null) {
            return _MicProhibited20!!
        }
        _MicProhibited20 = ImageVector.Builder(
            name = "MicProhibited20",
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
                moveToRelative(10f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2.1f, -0.7f)
                close()
                moveToRelative(-2.1f, 6.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
            }
        }.build()
        return _MicProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _MicProhibited20: ImageVector? = null
