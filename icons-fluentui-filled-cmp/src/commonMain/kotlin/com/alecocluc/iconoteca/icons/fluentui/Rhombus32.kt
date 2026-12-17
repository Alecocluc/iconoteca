package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rhombus32: ImageVector
    get() {
        if (_Rhombus32 != null) {
            return _Rhombus32!!
        }
        _Rhombus32 = ImageVector.Builder(
            name = "Rhombus32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.52f, 5f)
                curveTo(9.2f, 5f, 8f, 5.8f, 7.51f, 7.04f)
                lineToRelative(-6.2f, 15.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.32f, 27f)
                horizontalLineToRelative(17.16f)
                curveToRelative(1.33f, 0f, 2.52f, -0.8f, 3.01f, -2.04f)
                lineToRelative(6.2f, -15.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 27.68f, 5f)
                horizontalLineTo(10.52f)
                close()
            }
        }.build()
        return _Rhombus32!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus32: ImageVector? = null
