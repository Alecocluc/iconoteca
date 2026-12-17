package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeCircle20: ImageVector
    get() {
        if (_CodeCircle20 != null) {
            return _CodeCircle20!!
        }
        _CodeCircle20 = ImageVector.Builder(
            name = "CodeCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(9.96f, -3.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.92f, -0.4f)
                lineToRelative(-3.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineToRelative(3.5f, -8f)
                close()
                moveToRelative(-5.1f, 1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(5.21f, 10f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(6.29f, 0.7f)
                lineTo(14.79f, 10f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                close()
            }
        }.build()
        return _CodeCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _CodeCircle20: ImageVector? = null
