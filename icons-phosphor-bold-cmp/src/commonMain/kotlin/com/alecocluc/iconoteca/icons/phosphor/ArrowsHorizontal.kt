package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsHorizontal: ImageVector
    get() {
        if (_ArrowsHorizontal != null) {
            return _ArrowsHorizontal!!
        }
        _ArrowsHorizontal = ImageVector.Builder(
            name = "ArrowsHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 136.49f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(203f, 140f)
                horizontalLineTo(53f)
                lineToRelative(11.52f, 11.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                lineTo(53f, 116f)
                horizontalLineTo(203f)
                lineToRelative(-11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(32f, 32f)
                arcTo(12f, 12f, 0f, false, true, 240.49f, 136.49f)
                close()
            }
        }.build()
        return _ArrowsHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsHorizontal: ImageVector? = null
