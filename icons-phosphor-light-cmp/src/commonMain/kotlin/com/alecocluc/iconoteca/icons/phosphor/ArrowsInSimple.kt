package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsInSimple: ImageVector
    get() {
        if (_ArrowsInSimple != null) {
            return _ArrowsInSimple!!
        }
        _ArrowsInSimple = ImageVector.Builder(
            name = "ArrowsInSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.24f, 52.24f)
                lineTo(158.48f, 106f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(97.52f)
                lineToRelative(53.76f, -53.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
                moveTo(112f, 138f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(97.52f)
                lineTo(43.76f, 203.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(106f, 158.48f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(144f)
                arcTo(6f, 6f, 0f, false, false, 112f, 138f)
                close()
            }
        }.build()
        return _ArrowsInSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInSimple: ImageVector? = null
