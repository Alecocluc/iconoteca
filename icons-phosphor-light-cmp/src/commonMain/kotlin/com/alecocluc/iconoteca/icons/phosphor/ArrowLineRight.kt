package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineRight: ImageVector
    get() {
        if (_ArrowLineRight != null) {
            return _ArrowLineRight!!
        }
        _ArrowLineRight = ImageVector.Builder(
            name = "ArrowLineRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.24f, 123.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-72f, 72f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(169.51f, 134f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(169.51f)
                lineTo(107.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
                moveTo(216f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 216f, 34f)
                close()
            }
        }.build()
        return _ArrowLineRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineRight: ImageVector? = null
