package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowArcRight: ImageVector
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
                moveTo(236f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(54.3f)
                lineToRelative(-29.24f, -29f)
                arcTo(92f, 92f, 0f, false, false, 36f, 184f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(100f, 100f, 0f, false, true, 170.71f, -70.71f)
                lineTo(228f, 142.39f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowArcRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcRight: ImageVector? = null
