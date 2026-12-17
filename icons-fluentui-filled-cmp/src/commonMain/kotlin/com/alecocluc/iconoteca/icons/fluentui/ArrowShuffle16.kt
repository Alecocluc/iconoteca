package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffle16: ImageVector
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
                moveTo(12.28f, 3.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.26f, 0.27f)
                curveToRelative(-2.09f, 0.25f, -3.37f, 1.52f, -4.47f, 2.63f)
                lineToRelative(-0.04f, 0.04f)
                curveTo(5.71f, 8.73f, 4.66f, 9.75f, 2.75f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(2.56f, 0f, 4f, -1.45f, 5.24f, -2.68f)
                lineToRelative(0.04f, -0.04f)
                curveToRelative(1.05f, -1.05f, 1.95f, -1.93f, 3.33f, -2.2f)
                lineToRelative(-0.14f, 0.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveTo(2.75f, 4.75f)
                arcToRelative(6f, 6f, 0f, false, true, 4f, 1.52f)
                lineToRelative(-0.4f, 0.4f)
                lineToRelative(-0.09f, 0.1f)
                lineToRelative(-0.58f, 0.56f)
                arcToRelative(4.42f, 4.42f, 0f, false, false, -2.93f, -1.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(8.73f, 6.45f)
                arcToRelative(6.1f, 6.1f, 0f, false, true, -3.24f, -1.47f)
                lineToRelative(0.41f, -0.4f)
                lineToRelative(0.09f, -0.1f)
                lineToRelative(0.58f, -0.56f)
                curveToRelative(0.6f, 0.48f, 1.24f, 0.84f, 2.04f, 1f)
                lineToRelative(-0.14f, -0.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.26f, -0.27f)
                close()
            }
        }.build()
        return _ArrowShuffle16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle16: ImageVector? = null
