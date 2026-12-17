package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlagOff20: ImageVector
    get() {
        if (_FlagOff20 != null) {
            return _FlagOff20!!
        }
        _FlagOff20 = ImageVector.Builder(
            name = "FlagOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4f, 4.71f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(7.3f)
                lineToRelative(4.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(16.5f, 13f)
                horizontalLineToRelative(-1.38f)
                lineToRelative(-10f, -10f)
                horizontalLineTo(16.5f)
                curveToRelative(0.4f, 0f, 0.64f, 0.45f, 0.42f, 0.78f)
                lineTo(14.1f, 8f)
                lineToRelative(2.82f, 4.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.78f)
                close()
            }
        }.build()
        return _FlagOff20!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff20: ImageVector? = null
