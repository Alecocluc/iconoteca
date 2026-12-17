package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleOff20: ImageVector
    get() {
        if (_CircleOff20 != null) {
            return _CircleOff20!!
        }
        _CircleOff20 = ImageVector.Builder(
            name = "CircleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.3f, 16f)
                lineToRelative(1.85f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4f, 4.71f)
                arcTo(8f, 8f, 0f, false, false, 15.3f, 16f)
                close()
                moveToRelative(2.7f, -6f)
                curveToRelative(0f, 1.67f, -0.51f, 3.21f, -1.38f, 4.5f)
                lineTo(5.5f, 3.38f)
                arcTo(8f, 8f, 0f, false, true, 18f, 10f)
                close()
            }
        }.build()
        return _CircleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff20: ImageVector? = null
