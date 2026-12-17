package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineDownLeft: ImageVector
    get() {
        if (_ArrowLineDownLeft != null) {
            return _ArrowLineDownLeft!!
        }
        _ArrowLineDownLeft = ImageVector.Builder(
            name = "ArrowLineDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 200f)
                horizontalLineTo(64f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 40f)
                close()
                moveTo(181.66f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineTo(123.31f, 152f)
                lineToRelative(42.35f, 42.34f)
                arcTo(8f, 8f, 0f, false, true, 160f, 208f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(112f, 140.69f)
                lineToRelative(58.34f, -58.35f)
                arcTo(8f, 8f, 0f, false, true, 181.66f, 82.34f)
                close()
                moveTo(140.69f, 192f)
                lineToRelative(-34.34f, -34.34f)
                horizontalLineToRelative(0f)
                lineTo(72f, 123.31f)
                verticalLineTo(192f)
                close()
            }
        }.build()
        return _ArrowLineDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownLeft: ImageVector? = null
