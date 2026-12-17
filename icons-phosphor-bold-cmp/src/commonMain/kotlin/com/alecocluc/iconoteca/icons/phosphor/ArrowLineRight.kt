package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLineRight: ImageVector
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
                moveTo(184.49f, 119.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-72f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(147f, 140f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(147f)
                lineTo(95.51f, 64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                close()
                moveTo(216f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 216f, 28f)
                close()
            }
        }.build()
        return _ArrowLineRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineRight: ImageVector? = null
