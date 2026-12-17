package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineUpRight24: ImageVector
    get() {
        if (_ArrowOutlineUpRight24 != null) {
            return _ArrowOutlineUpRight24!!
        }
        _ArrowOutlineUpRight24 = ImageVector.Builder(
            name = "ArrowOutlineUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.83f, 2.01f)
                curveToRelative(1.24f, -0.14f, 2.3f, 0.91f, 2.16f, 2.16f)
                lineToRelative(-1.34f, 12.06f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, -3.32f, 1.16f)
                lineToRelative(-1.27f, -1.27f)
                lineToRelative(-5.3f, 5.3f)
                curveToRelative(-0.76f, 0.77f, -2f, 0.77f, -2.76f, 0f)
                lineTo(2.57f, 16f)
                curveToRelative(-0.76f, -0.76f, -0.76f, -2f, 0f, -2.76f)
                lineToRelative(5.3f, -5.3f)
                lineToRelative(-1.26f, -1.27f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, 1.16f, -3.32f)
                lineToRelative(12.06f, -1.34f)
                close()
            }
        }.build()
        return _ArrowOutlineUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineUpRight24: ImageVector? = null
