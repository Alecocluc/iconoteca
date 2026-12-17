package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffleOff20: ImageVector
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
                lineTo(6.09f, 6.8f)
                arcTo(8.12f, 8.12f, 0f, false, false, 2.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                curveToRelative(2.42f, 0f, 4.02f, 1.02f, 5.52f, 2.33f)
                lineToRelative(0.31f, -0.3f)
                lineToRelative(0.7f, 0.72f)
                curveTo(7.2f, 11.45f, 5.48f, 13f, 2.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(3.4f, 0f, 5.4f, -1.83f, 7.25f, -3.55f)
                lineToRelative(0.7f, 0.71f)
                lineToRelative(-0.2f, 0.2f)
                curveToRelative(0.53f, 0.47f, 1.1f, 0.92f, 1.72f, 1.32f)
                lineToRelative(5.18f, 5.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(12.12f, 10.7f)
                lineToRelative(1.14f, 1.14f)
                horizontalLineToRelative(0.19f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(0.71f, 0.7f)
                lineToRelative(0.94f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(16.29f, 13f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -1.32f, -0.15f)
                close()
                moveTo(10.52f, 8.4f)
                lineToRelative(0.71f, 0.71f)
                curveToRelative(1.39f, -1.16f, 2.9f, -2.05f, 5.06f, -2.1f)
                lineToRelative(-1.14f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(16.3f, 6f)
                curveToRelative(-2.54f, 0.06f, -4.28f, 1.14f, -5.78f, 2.4f)
                close()
            }
        }.build()
        return _ArrowShuffleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff20: ImageVector? = null
