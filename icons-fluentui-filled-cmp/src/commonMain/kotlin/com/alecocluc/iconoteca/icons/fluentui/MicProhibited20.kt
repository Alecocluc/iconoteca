package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicProhibited20: ImageVector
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
                moveTo(9.2f, 13f)
                arcTo(5.51f, 5.51f, 0f, false, true, 12f, 9.6f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3.2f, 3f)
                close()
                moveToRelative(0.3f, 4.5f)
                verticalLineToRelative(-0.7f)
                curveToRelative(-0.32f, -0.7f, -0.5f, -1.48f, -0.5f, -2.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5f, 5.48f)
                verticalLineToRelative(2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(5f, 1.5f)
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
