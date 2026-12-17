package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineDownRight: ImageVector
    get() {
        if (_ArrowLineDownRight != null) {
            return _ArrowLineDownRight!!
        }
        _ArrowLineDownRight = ImageVector.Builder(
            name = "ArrowLineDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 104f)
                lineTo(192f, 200f)
                lineTo(96f, 200f)
                lineTo(192f, 104f)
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
                moveToRelative(-24f, 64f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineTo(132.69f, 152f)
                lineTo(74.34f, 93.66f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 82.34f)
                lineTo(144f, 140.69f)
                lineToRelative(42.34f, -42.35f)
                arcTo(8f, 8f, 0f, false, true, 200f, 104f)
                close()
                moveToRelative(-16f, 19.31f)
                lineToRelative(-34.34f, 34.35f)
                horizontalLineToRelative(0f)
                lineTo(115.31f, 192f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _ArrowLineDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownRight: ImageVector? = null
