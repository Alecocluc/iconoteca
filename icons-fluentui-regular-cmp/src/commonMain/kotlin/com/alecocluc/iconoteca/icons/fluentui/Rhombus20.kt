package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rhombus20: ImageVector
    get() {
        if (_Rhombus20 != null) {
            return _Rhombus20!!
        }
        _Rhombus20 = ImageVector.Builder(
            name = "Rhombus20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.89f, 4.3f)
                arcTo(2f, 2f, 0f, false, true, 6.76f, 3f)
                horizontalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, true, 1.87f, 2.7f)
                lineToRelative(-3.76f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, -1.87f, 1.3f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -1.87f, -2.7f)
                lineToRelative(3.76f, -10f)
                close()
                moveTo(6.76f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.93f, 0.65f)
                lineToRelative(-3.76f, 10f)
                arcTo(1f, 1f, 0f, false, false, 3f, 16f)
                horizontalLineToRelative(10.24f)
                arcToRelative(1f, 1f, 0f, false, false, 0.93f, -0.65f)
                lineToRelative(3.76f, -10f)
                arcTo(1f, 1f, 0f, false, false, 17f, 4f)
                horizontalLineTo(6.76f)
                close()
            }
        }.build()
        return _Rhombus20!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus20: ImageVector? = null
