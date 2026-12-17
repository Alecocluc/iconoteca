package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineUpRight: ImageVector
    get() {
        if (_ArrowLineUpRight != null) {
            return _ArrowLineUpRight!!
        }
        _ArrowLineUpRight = ImageVector.Builder(
            name = "ArrowLineUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 216f)
                close()
                moveTo(80f, 174f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -1.76f)
                lineTo(186f, 70.49f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(81.51f)
                lineTo(75.76f, 163.76f)
                arcTo(6f, 6f, 0f, false, false, 80f, 174f)
                close()
            }
        }.build()
        return _ArrowLineUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpRight: ImageVector? = null
