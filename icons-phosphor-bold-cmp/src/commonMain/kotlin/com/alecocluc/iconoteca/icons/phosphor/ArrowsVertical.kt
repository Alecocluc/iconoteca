package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsVertical: ImageVector
    get() {
        if (_ArrowsVertical != null) {
            return _ArrowsVertical!!
        }
        _ArrowsVertical = ImageVector.Builder(
            name = "ArrowsVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.49f, 191.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 203f)
                verticalLineTo(53f)
                lineTo(104.49f, 64.49f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(140f, 53f)
                verticalLineTo(203f)
                lineToRelative(11.51f, -11.52f)
                arcTo(12f, 12f, 0f, false, true, 168.49f, 191.51f)
                close()
            }
        }.build()
        return _ArrowsVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsVertical: ImageVector? = null
