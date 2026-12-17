package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffleOff32: ImageVector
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
                moveToRelative(20.06f, 21.47f)
                lineToRelative(8.23f, 8.24f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(6.1f, 6.1f)
                curveTo(7.09f, 9.3f, 5.64f, 9f, 4f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                curveToRelative(3.63f, 0f, 6.1f, 1.72f, 8.5f, 3.96f)
                lineToRelative(0.53f, -0.52f)
                lineToRelative(1.06f, 1.06f)
                curveTo(11.13f, 18.45f, 8.43f, 21f, 4f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                curveToRelative(5.34f, 0f, 8.59f, -3.17f, 11.5f, -6.09f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(-0.48f, 0.49f)
                curveToRelative(1.2f, 1.12f, 2.49f, 2.2f, 3.98f, 3.01f)
                close()
                moveToRelative(7.41f, 2.47f)
                lineToRelative(-3.05f, -3.06f)
                curveToRelative(0.37f, 0.06f, 0.76f, 0.1f, 1.16f, 0.11f)
                lineToRelative(-1.79f, -1.78f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-1.24f, 1.23f)
                close()
                moveToRelative(-9.45f, -9.46f)
                lineToRelative(-1.42f, -1.42f)
                curveToRelative(2.35f, -2.11f, 5.1f, -3.93f, 9f, -4.05f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(1.78f, -1.78f)
                curveToRelative(-3.15f, 0.12f, -5.42f, 1.55f, -7.56f, 3.47f)
                close()
            }
        }.build()
        return _ArrowShuffleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff32: ImageVector? = null
