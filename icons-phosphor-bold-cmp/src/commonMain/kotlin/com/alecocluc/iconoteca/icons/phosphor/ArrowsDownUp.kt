package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsDownUp: ImageVector
    get() {
        if (_ArrowsDownUp != null) {
            return _ArrowsDownUp!!
        }
        _ArrowsDownUp = ImageVector.Builder(
            name = "ArrowsDownUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120.49f, 167.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(68f, 179f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(179f)
                lineToRelative(11.51f, -11.52f)
                arcTo(12f, 12f, 0f, false, true, 120.49f, 167.51f)
                close()
                moveToRelative(96f, -96f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(164f, 77f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(77f)
                lineToRelative(11.51f, 11.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _ArrowsDownUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsDownUp: ImageVector? = null
