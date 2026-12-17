package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EraserSegment24: ImageVector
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
                moveTo(12.65f, 2.64f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.2f, 0.02f)
                lineToRelative(4.9f, 5f)
                curveToRelative(0.86f, 0.89f, 0.86f, 2.3f, 0f, 3.17f)
                lineToRelative(-8.59f, 8.67f)
                horizontalLineToRelative(3.95f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(9.85f)
                curveToRelative(-0.6f, 0.03f, -1.22f, -0.18f, -1.7f, -0.64f)
                lineToRelative(-5.09f, -5.01f)
                curveToRelative(-0.9f, -0.88f, -0.9f, -2.32f, 0f, -3.2f)
                lineToRelative(9.6f, -9.51f)
                close()
                moveTo(9.8f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.47f, -0.22f)
                lineToRelative(1.47f, -1.48f)
                lineToRelative(-6.1f, -6.1f)
                lineTo(4.1f, 13.2f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.07f)
                lineToRelative(5.1f, 5f)
                curveToRelative(0.15f, 0.15f, 0.35f, 0.23f, 0.54f, 0.22f)
                horizontalLineToRelative(0.05f)
                close()
            }
        }.build()
        return _EraserSegment24!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSegment24: ImageVector? = null
