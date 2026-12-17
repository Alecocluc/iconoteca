package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EraserSegment20: ImageVector
    get() {
        if (_EraserSegment20 != null) {
            return _EraserSegment20!!
        }
        _EraserSegment20 = ImageVector.Builder(
            name = "EraserSegment20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.32f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(2.44f, 11.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(4.24f, 4.24f)
                curveToRelative(0.31f, 0.32f, 0.73f, 0.46f, 1.14f, 0.44f)
                horizontalLineToRelative(6.27f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(9.36f)
                lineToRelative(8.2f, -8.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-4.24f, -4.24f)
                close()
                moveToRelative(-1.42f, 0.7f)
                curveToRelative(0.2f, -0.19f, 0.52f, -0.19f, 0.71f, 0f)
                lineToRelative(4.24f, 4.25f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                lineToRelative(-6.36f, 6.37f)
                lineToRelative(-4.95f, -4.95f)
                lineToRelative(6.36f, -6.36f)
                close()
                moveToRelative(-7.07f, 7.08f)
                lineToRelative(4.95f, 4.95f)
                lineToRelative(-1.69f, 1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(3.14f, 12.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.7f, -1.7f)
                close()
            }
        }.build()
        return _EraserSegment20!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSegment20: ImageVector? = null
