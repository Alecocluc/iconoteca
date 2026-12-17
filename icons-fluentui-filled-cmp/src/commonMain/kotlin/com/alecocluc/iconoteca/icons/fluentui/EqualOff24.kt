package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EqualOff24: ImageVector
    get() {
        if (_EqualOff24 != null) {
            return _EqualOff24!!
        }
        _EqualOff24 = ImageVector.Builder(
            name = "EqualOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(6.94f, 8f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(4.94f)
                lineToRelative(4f, 4f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10.94f)
                lineToRelative(5.78f, 5.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(20f, 14f)
                horizontalLineToRelative(-2.82f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveToRelative(-8.82f, -6f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-8.82f)
                close()
            }
        }.build()
        return _EqualOff24!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff24: ImageVector? = null
