package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffleOff16: ImageVector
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
                moveToRelative(11.65f, 12.35f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.7f, 5.42f)
                arcTo(5.85f, 5.85f, 0f, false, false, 2.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(1.45f, 0f, 2.5f, 0.56f, 3.48f, 1.35f)
                lineToRelative(0.35f, -0.31f)
                lineToRelative(0.7f, 0.7f)
                curveTo(5.7f, 8.96f, 4.48f, 10f, 2.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(2.41f, 0f, 3.9f, -1.33f, 5.25f, -2.55f)
                lineToRelative(0.7f, 0.71f)
                lineToRelative(-0.19f, 0.17f)
                curveToRelative(0.38f, 0.31f, 0.78f, 0.6f, 1.22f, 0.85f)
                lineToRelative(2.17f, 2.17f)
                close()
                moveTo(12.1f, 10f)
                lineToRelative(1.3f, 1.3f)
                lineToRelative(0.44f, -0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                lineToRelative(-0.18f, -0.01f)
                close()
                moveTo(8.56f, 6.43f)
                lineToRelative(0.71f, 0.72f)
                curveToRelative(0.86f, -0.64f, 1.8f, -1.1f, 3.02f, -1.15f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, -3.74f, 1.43f)
                close()
            }
        }.build()
        return _ArrowShuffleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff16: ImageVector? = null
