package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rhombus28: ImageVector
    get() {
        if (_Rhombus28 != null) {
            return _Rhombus28!!
        }
        _Rhombus28 = ImageVector.Builder(
            name = "Rhombus28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.55f, 5.93f)
                arcTo(3f, 3f, 0f, false, true, 9.35f, 4f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, true, 2.8f, 4.07f)
                lineToRelative(-5.36f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, -2.8f, 1.93f)
                horizontalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, -2.8f, -4.07f)
                lineToRelative(5.35f, -14f)
                close()
            }
        }.build()
        return _Rhombus28!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus28: ImageVector? = null
