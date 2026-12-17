package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffleOff20: ImageVector
    get() {
        if (_ArrowShuffleOff20 != null) {
            return _ArrowShuffleOff20!!
        }
        _ArrowShuffleOff20 = ImageVector.Builder(
            name = "ArrowShuffleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, -2.4f, -0.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(2.24f, 0f, 3.67f, 0.97f, 5.02f, 2.29f)
                lineToRelative(0.4f, -0.42f)
                lineToRelative(0.7f, 0.7f)
                curveTo(7.14f, 11.44f, 5.6f, 13f, 2.75f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(3.53f, 0f, 5.47f, -2.03f, 7.18f, -3.86f)
                lineToRelative(0.7f, 0.7f)
                curveToRelative(-0.13f, 0.16f, -0.28f, 0.31f, -0.43f, 0.47f)
                curveToRelative(0.85f, 0.82f, 1.8f, 1.6f, 3f, 2.1f)
                lineToRelative(1.43f, 1.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, 1.04f)
                lineToRelative(1.48f, 1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(12.16f, 10.74f)
                lineToRelative(2.08f, 2.08f)
                lineToRelative(0.69f, -0.69f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.67f, 0.67f)
                arcToRelative(6.32f, 6.32f, 0f, false, true, -0.38f, -0.06f)
                close()
                moveToRelative(-4.75f, -4.75f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(6.92f, 6.92f, 0f, false, true, 4.07f, -2.15f)
                lineToRelative(-0.67f, 0.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.75f, 0.75f)
                curveToRelative(-2.3f, 0.21f, -3.9f, 1.34f, -5.21f, 2.6f)
                close()
            }
        }.build()
        return _ArrowShuffleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff20: ImageVector? = null
