package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsSplit: ImageVector
    get() {
        if (_ArrowsSplit != null) {
            return _ArrowsSplit!!
        }
        _ArrowsSplit = ImageVector.Builder(
            name = "ArrowsSplit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 192.49f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(180f, 187f)
                verticalLineTo(141f)
                lineTo(128f, 89f)
                lineTo(76f, 141f)
                verticalLineTo(187f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(52f, 187f)
                verticalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, true, 3.51f, -8.49f)
                lineTo(116f, 67f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(67f)
                lineToRelative(60.49f, 60.48f)
                arcTo(12f, 12f, 0f, false, true, 204f, 136f)
                verticalLineToRelative(51f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _ArrowsSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSplit: ImageVector? = null
