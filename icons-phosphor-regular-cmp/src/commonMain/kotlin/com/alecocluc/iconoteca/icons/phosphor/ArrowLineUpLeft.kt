package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowLineUpLeft: ImageVector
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
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
                moveTo(64f, 160f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(75.31f)
                lineToRelative(98.34f, 98.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(83.31f, 64f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, false, 64f, 160f)
                close()
            }
        }.build()
        return _ArrowLineUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpLeft: ImageVector? = null
