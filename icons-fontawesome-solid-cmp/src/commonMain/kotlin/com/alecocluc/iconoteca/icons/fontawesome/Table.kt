package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Table: ImageVector
    get() {
        if (_Table != null) {
            return _Table!!
        }
        _Table = ImageVector.Builder(
            name = "Table",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-320f, 0f)
                lineToRelative(-6.5f, -0.3f)
                curveTo(25.2f, 476.4f, 0f, 449.1f, 0f, 416f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                close()
                moveTo(64f, 320f)
                lineToRelative(0f, 96f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-128f, 0f)
                close()
                moveToRelative(192f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-128f, 0f)
                close()
                moveTo(64f, 256f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 96f)
                close()
                moveToRelative(192f, 0f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 96f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
