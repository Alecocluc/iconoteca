package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractCircle28: ImageVector
    get() {
        if (_SubtractCircle28 != null) {
            return _SubtractCircle28!!
        }
        _SubtractCircle28 = ImageVector.Builder(
            name = "SubtractCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
                moveToRelative(5.25f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.5f)
                close()
            }
        }.build()
        return _SubtractCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractCircle28: ImageVector? = null
