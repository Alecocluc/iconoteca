package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineUpLeft: ImageVector
    get() {
        if (_ArrowLineUpLeft != null) {
            return _ArrowLineUpLeft!!
        }
        _ArrowLineUpLeft = ImageVector.Builder(
            name = "ArrowLineUpLeft",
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
                moveTo(64f, 156f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(65.66f)
                lineTo(173.17f, 170.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(73.66f, 60f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcTo(4f, 4f, 0f, false, false, 64f, 156f)
                close()
            }
        }.build()
        return _ArrowLineUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpLeft: ImageVector? = null
