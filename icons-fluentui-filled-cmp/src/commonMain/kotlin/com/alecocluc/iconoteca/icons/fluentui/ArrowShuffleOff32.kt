package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffleOff32: ImageVector
    get() {
        if (_ArrowShuffleOff32 != null) {
            return _ArrowShuffleOff32!!
        }
        _ArrowShuffleOff32 = ImageVector.Builder(
            name = "ArrowShuffleOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(25.05f, 26.46f)
                lineToRelative(3.24f, 3.25f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(5.57f, 5.57f)
                arcToRelative(12.2f, 12.2f, 0f, false, false, -3.61f, -0.53f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                curveToRelative(3.43f, 0f, 5.73f, 1.56f, 7.95f, 3.7f)
                lineToRelative(0.65f, -0.68f)
                lineToRelative(1.06f, 1.06f)
                curveToRelative(-2.83f, 2.95f, -5.35f, 5.42f, -9.66f, 5.42f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                curveToRelative(5.45f, 0f, 8.65f, -3.25f, 11.43f, -6.15f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(-0.68f, 0.7f)
                curveToRelative(1.37f, 1.31f, 2.9f, 2.54f, 4.75f, 3.37f)
                lineToRelative(2.48f, 2.47f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                close()
                moveToRelative(-0.88f, -5.83f)
                lineTo(27.53f, 24f)
                lineToRelative(1.1f, -1.1f)
                curveToRelative(0.5f, -0.5f, 0.5f, -1.29f, 0f, -1.77f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(1.3f, 1.32f)
                arcToRelative(9.72f, 9.72f, 0f, false, true, -0.5f, -0.07f)
                close()
                moveToRelative(-7.8f, -7.79f)
                lineToRelative(1.78f, 1.77f)
                curveToRelative(1.88f, -1.73f, 3.84f, -3.03f, 6.53f, -3.3f)
                lineToRelative(-1.31f, 1.3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, 1.77f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(-3.64f, 0.28f, -6.23f, 2.05f, -8.4f, 4.06f)
                close()
            }
        }.build()
        return _ArrowShuffleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff32: ImageVector? = null
