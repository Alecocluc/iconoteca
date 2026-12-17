package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffleOff16: ImageVector
    get() {
        if (_ArrowShuffleOff16 != null) {
            return _ArrowShuffleOff16!!
        }
        _ArrowShuffleOff16 = ImageVector.Builder(
            name = "ArrowShuffleOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 12.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.07f, 3.07f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, -1.47f, -0.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(1.24f, 0f, 2.12f, 0.43f, 2.93f, 1.08f)
                lineToRelative(0.48f, -0.46f)
                lineToRelative(0.7f, 0.7f)
                curveTo(5.66f, 8.8f, 4.62f, 9.75f, 2.76f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(2.52f, 0f, 3.96f, -1.4f, 5.18f, -2.62f)
                lineToRelative(0.7f, 0.71f)
                lineToRelative(-0.39f, 0.39f)
                curveToRelative(0.56f, 0.46f, 1.19f, 0.88f, 1.94f, 1.16f)
                lineToRelative(0.86f, 0.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.96f, 0.96f)
                close()
                moveTo(11f, 8.9f)
                lineToRelative(2.47f, 2.45f)
                lineToRelative(0.31f, -0.31f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.27f, 0.42f)
                close()
                moveTo(8.34f, 6.2f)
                lineToRelative(1.06f, 1.07f)
                curveToRelative(0.58f, -0.45f, 1.2f, -0.79f, 1.97f, -0.94f)
                lineToRelative(-0.14f, 0.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.26f, 0.27f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, -3.15f, 1.4f)
                close()
            }
        }.build()
        return _ArrowShuffleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff16: ImageVector? = null
