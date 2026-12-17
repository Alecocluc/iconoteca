package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pen20: ImageVector
    get() {
        if (_Pen20 != null) {
            return _Pen20!!
        }
        _Pen20 = ImageVector.Builder(
            name = "Pen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-0.66f, 0.67f)
                lineToRelative(0.33f, 0.34f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineToRelative(-0.94f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.94f, -0.94f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-0.34f, -0.33f)
                lineToRelative(-7.98f, 7.98f)
                curveToRelative(-0.34f, 0.34f, -0.77f, 0.57f, -1.24f, 0.68f)
                lineToRelative(-3.92f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.6f)
                lineToRelative(0.88f, -3.95f)
                curveToRelative(0.1f, -0.45f, 0.33f, -0.86f, 0.66f, -1.2f)
                lineToRelative(9.37f, -9.37f)
                close()
            }
        }.build()
        return _Pen20!!
    }

@Suppress("ObjectPropertyName")
private var _Pen20: ImageVector? = null
