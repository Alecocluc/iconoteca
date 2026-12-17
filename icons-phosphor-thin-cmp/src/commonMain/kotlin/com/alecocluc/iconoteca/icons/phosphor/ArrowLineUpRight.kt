package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineUpRight: ImageVector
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
                moveTo(220f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 216f)
                close()
                moveTo(80f, 172f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineTo(188f, 65.66f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(86.34f)
                lineTo(77.17f, 165.17f)
                arcTo(4f, 4f, 0f, false, false, 80f, 172f)
                close()
            }
        }.build()
        return _ArrowLineUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpRight: ImageVector? = null
