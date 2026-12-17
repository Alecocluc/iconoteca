package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowArcRight: ImageVector
    get() {
        if (_ArrowArcRight != null) {
            return _ArrowArcRight!!
        }
        _ArrowArcRight = ImageVector.Builder(
            name = "ArrowArcRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(44.6f)
                lineToRelative(-22.36f, -22.21f)
                arcTo(88f, 88f, 0f, false, false, 40f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(104f, 104f, 0f, false, true, 177.54f, -73.54f)
                lineTo(224f, 132.77f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowArcRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcRight: ImageVector? = null
