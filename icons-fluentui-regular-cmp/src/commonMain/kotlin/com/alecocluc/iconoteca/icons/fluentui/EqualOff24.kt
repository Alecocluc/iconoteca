package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EqualOff24: ImageVector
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
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.69f)
                lineToRelative(5f, 5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(11.19f)
                lineToRelative(5.78f, 5.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(20.25f, 14.5f)
                horizontalLineToRelative(-2.57f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(1.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(11.18f, 8f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(7.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-9.07f)
                close()
            }
        }.build()
        return _EqualOff24!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff24: ImageVector? = null
