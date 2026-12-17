package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsMerge: ImageVector
    get() {
        if (_ArrowsMerge != null) {
            return _ArrowsMerge!!
        }
        _ArrowsMerge = ImageVector.Builder(
            name = "ArrowsMerge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 40f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -1.76f, 4.24f)
                lineTo(134f, 162.49f)
                verticalLineToRelative(55f)
                lineToRelative(21.76f, -21.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(122f, 217.51f)
                verticalLineToRelative(-55f)
                lineTo(67.76f, 108.24f)
                arcTo(6f, 6f, 0f, false, true, 66f, 104f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(61.51f)
                lineToRelative(50f, 50f)
                lineToRelative(50f, -50f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowsMerge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMerge: ImageVector? = null
