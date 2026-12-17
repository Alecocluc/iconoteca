package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffle20: ImageVector
    get() {
        if (_ArrowShuffle20 != null) {
            return _ArrowShuffle20!!
        }
        _ArrowShuffle20 = ImageVector.Builder(
            name = "ArrowShuffle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.85f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(16.3f, 6f)
                curveToRelative(-3.33f, 0.07f, -5.29f, 1.9f, -7.1f, 3.6f)
                lineToRelative(-0.04f, 0.03f)
                curveTo(7.28f, 11.4f, 5.53f, 13f, 2.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(3.45f, 0f, 5.45f, -1.87f, 7.3f, -3.6f)
                lineToRelative(0.04f, -0.03f)
                curveTo(11.68f, 8.65f, 13.4f, 7.07f, 16.3f, 7f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(2.5f, 6f)
                curveToRelative(2.81f, 0f, 4.66f, 1.24f, 6.26f, 2.64f)
                lineToRelative(-0.28f, 0.26f)
                lineToRelative(-0.46f, 0.43f)
                curveTo(6.52f, 8.03f, 4.92f, 7f, 2.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(13.8f, 8f)
                curveToRelative(-2.7f, -0.06f, -4.5f, -1.28f, -6.06f, -2.64f)
                lineToRelative(0.28f, -0.26f)
                lineToRelative(0.46f, -0.43f)
                curveToRelative(1.46f, 1.27f, 3f, 2.27f, 5.31f, 2.33f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(16.3f, 14f)
                close()
            }
        }.build()
        return _ArrowShuffle20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle20: ImageVector? = null
