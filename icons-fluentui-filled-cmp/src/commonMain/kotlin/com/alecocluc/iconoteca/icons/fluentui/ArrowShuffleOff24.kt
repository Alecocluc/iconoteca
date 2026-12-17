package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffleOff24: ImageVector
    get() {
        if (_ArrowShuffleOff24 != null) {
            return _ArrowShuffleOff24!!
        }
        _ArrowShuffleOff24 = ImageVector.Builder(
            name = "ArrowShuffleOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(3.7f, 3.7f)
                arcTo(8.81f, 8.81f, 0f, false, false, 3f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                curveToRelative(2.48f, 0f, 4.19f, 1.18f, 5.89f, 2.8f)
                arcToRelative(85f, 85f, 0f, false, false, 0.67f, -0.68f)
                lineToRelative(0.7f, 0.7f)
                curveTo(8.05f, 13.6f, 6.14f, 15.5f, 3f, 15.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                curveToRelative(4.05f, 0f, 6.5f, -2.52f, 8.63f, -4.72f)
                lineToRelative(0.05f, -0.04f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-0.57f, 0.6f)
                arcToRelative(12.4f, 12.4f, 0f, false, false, 4.18f, 2.8f)
                lineToRelative(1.68f, 1.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.3f, 1.29f)
                lineToRelative(1.85f, 1.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(14.3f, 12.18f)
                lineToRelative(3.47f, 3.47f)
                lineToRelative(0.66f, -0.66f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.63f, 1.11f)
                close()
                moveToRelative(-5.17f, -5.17f)
                lineToRelative(1.42f, 1.42f)
                curveToRelative(1.38f, -1.19f, 2.83f, -2.03f, 4.74f, -2.14f)
                lineToRelative(-0.78f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineToRelative(0.8f, 0.8f)
                curveToRelative(-2.62f, 0.11f, -4.56f, 1.3f, -6.18f, 2.72f)
                close()
            }
        }.build()
        return _ArrowShuffleOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffleOff24: ImageVector? = null
