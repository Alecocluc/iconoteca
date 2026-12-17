package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffle16: ImageVector
    get() {
        if (_ArrowShuffle16 != null) {
            return _ArrowShuffle16!!
        }
        _ArrowShuffle16 = ImageVector.Builder(
            name = "ArrowShuffle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.35f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.65f, 0.65f)
                curveToRelative(-2.33f, 0.08f, -3.78f, 1.4f, -5.1f, 2.6f)
                lineToRelative(-0.04f, 0.03f)
                curveTo(5.78f, 8.89f, 4.53f, 10f, 2.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(2.44f, 0f, 3.95f, -1.37f, 5.3f, -2.6f)
                lineToRelative(0.04f, -0.03f)
                curveToRelative(1.33f, -1.22f, 2.54f, -2.3f, 4.45f, -2.37f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveTo(2.5f, 5f)
                curveToRelative(1.83f, 0f, 3.13f, 0.77f, 4.24f, 1.67f)
                lineToRelative(-0.25f, 0.22f)
                lineToRelative(-0.5f, 0.46f)
                arcTo(5.35f, 5.35f, 0f, false, false, 2.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(9.8f, 6f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -4.04f, -1.67f)
                lineToRelative(0.25f, -0.22f)
                lineToRelative(0.5f, -0.46f)
                arcTo(5.4f, 5.4f, 0f, false, false, 12.3f, 10f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.65f, -0.65f)
                close()
            }
        }.build()
        return _ArrowShuffle16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle16: ImageVector? = null
