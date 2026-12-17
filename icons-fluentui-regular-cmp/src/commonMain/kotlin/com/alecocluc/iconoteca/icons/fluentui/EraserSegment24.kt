package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EraserSegment24: ImageVector
    get() {
        if (_EraserSegment24 != null) {
            return _EraserSegment24!!
        }
        _EraserSegment24 = ImageVector.Builder(
            name = "EraserSegment24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.84f, 2.66f)
                curveToRelative(-0.87f, -0.89f, -2.3f, -0.9f, -3.19f, -0.02f)
                lineToRelative(-9.6f, 9.5f)
                curveToRelative(-0.89f, 0.89f, -0.89f, 2.33f, 0.01f, 3.21f)
                lineToRelative(5.1f, 5f)
                curveToRelative(0.47f, 0.47f, 1.08f, 0.68f, 1.69f, 0.65f)
                horizontalLineToRelative(6.26f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-3.95f)
                lineToRelative(8.58f, -8.67f)
                curveToRelative(0.87f, -0.88f, 0.87f, -2.28f, 0.01f, -3.16f)
                lineToRelative(-4.9f, -5f)
                close()
                moveTo(9.75f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, -0.21f)
                lineToRelative(-5.1f, -5.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.07f)
                lineToRelative(1.53f, -1.51f)
                lineToRelative(6.1f, 6.1f)
                lineToRelative(-1.47f, 1.48f)
                curveToRelative(-0.13f, 0.13f, -0.3f, 0.2f, -0.47f, 0.22f)
                horizontalLineToRelative(-0.05f)
                close()
                moveToRelative(3.96f, -15.8f)
                curveToRelative(0.3f, -0.29f, 0.77f, -0.29f, 1.06f, 0.01f)
                lineToRelative(4.91f, 5.01f)
                curveToRelative(0.29f, 0.3f, 0.29f, 0.76f, 0f, 1.05f)
                lineToRelative(-6.89f, 6.96f)
                lineToRelative(-6.09f, -6.09f)
                lineToRelative(7f, -6.94f)
                close()
            }
        }.build()
        return _EraserSegment24!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSegment24: ImageVector? = null
