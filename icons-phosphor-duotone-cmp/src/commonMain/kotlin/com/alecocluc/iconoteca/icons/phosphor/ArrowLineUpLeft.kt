package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineUpLeft: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 56f)
                lineTo(64f, 152f)
                verticalLineTo(56f)
                close()
            }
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
                moveTo(56f, 152f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineTo(123.31f, 104f)
                lineToRelative(58.35f, 58.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(112f, 115.31f)
                lineTo(69.66f, 157.66f)
                arcTo(8f, 8f, 0f, false, true, 56f, 152f)
                close()
                moveToRelative(16f, -19.31f)
                lineToRelative(34.34f, -34.35f)
                horizontalLineToRelative(0f)
                lineTo(140.69f, 64f)
                horizontalLineTo(72f)
                close()
            }
        }.build()
        return _ArrowLineUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpLeft: ImageVector? = null
