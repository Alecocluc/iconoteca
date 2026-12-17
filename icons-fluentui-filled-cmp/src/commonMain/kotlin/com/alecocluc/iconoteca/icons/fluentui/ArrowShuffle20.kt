package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffle20: ImageVector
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
                moveTo(15.78f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.75f, 0.75f)
                curveToRelative(-3.09f, 0.28f, -4.88f, 2.2f, -6.47f, 3.9f)
                lineToRelative(-0.05f, 0.06f)
                curveTo(7.2f, 11.38f, 5.65f, 13f, 2.75f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(3.58f, 0f, 5.53f, -2.09f, 7.25f, -3.94f)
                lineToRelative(0.05f, -0.05f)
                curveToRelative(1.58f, -1.7f, 2.98f, -3.17f, 5.34f, -3.46f)
                lineToRelative(-0.67f, 0.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(2.75f, 5.5f)
                curveToRelative(2.78f, 0f, 4.58f, 1.26f, 6.05f, 2.7f)
                lineToRelative(-0.48f, 0.5f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-0.45f, 0.49f)
                curveTo(6.42f, 7.97f, 4.99f, 7f, 2.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                close()
                moveToRelative(12.72f, 8.97f)
                curveToRelative(-2.34f, -0.21f, -3.94f, -1.37f, -5.27f, -2.66f)
                lineToRelative(0.49f, -0.51f)
                lineToRelative(0.09f, -0.1f)
                lineToRelative(0.45f, -0.49f)
                curveToRelative(1.17f, 1.14f, 2.4f, 2.02f, 4.16f, 2.24f)
                lineToRelative(-0.67f, -0.67f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.75f, -0.75f)
                close()
            }
        }.build()
        return _ArrowShuffle20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle20: ImageVector? = null
