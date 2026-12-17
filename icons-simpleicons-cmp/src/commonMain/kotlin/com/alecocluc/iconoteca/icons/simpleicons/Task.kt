package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Task: ImageVector
    get() {
        if (_Task != null) {
            return _Task!!
        }
        _Task = ImageVector.Builder(
            name = "Task",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.857f, 18.013f)
                lineTo(11.736f, 24f)
                verticalLineTo(12.456f)
                lineTo(1.857f, 6.468f)
                close()
                moveToRelative(20.286f, 0f)
                verticalLineTo(6.468f)
                lineToRelative(-9.879f, 5.988f)
                verticalLineTo(24f)
                close()
                moveToRelative(-0.246f, -12.014f)
                lineTo(12f, 0f)
                lineTo(2.103f, 5.999f)
                lineTo(12f, 11.998f)
                close()
            }
        }.build()
        return _Task!!
    }

@Suppress("ObjectPropertyName")
private var _Task: ImageVector? = null
