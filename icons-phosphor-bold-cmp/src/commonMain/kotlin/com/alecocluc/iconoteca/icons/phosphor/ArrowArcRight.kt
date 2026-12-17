package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowArcRight: ImageVector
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
                moveTo(244f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(34.9f)
                lineToRelative(-15.48f, -15.37f)
                arcTo(84f, 84f, 0f, false, false, 44f, 184f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(108f, 108f, 0f, false, true, 184.37f, -76.37f)
                lineTo(220f, 123.16f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowArcRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcRight: ImageVector? = null
