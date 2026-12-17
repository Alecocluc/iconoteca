package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlowSparkle16: ImageVector
    get() {
        if (_FlowSparkle16 != null) {
            return _FlowSparkle16!!
        }
        _FlowSparkle16 = ImageVector.Builder(
            name = "FlowSparkle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(10.82f, 6.24f)
                lineToRelative(0.3f, 0.92f)
                arcToRelative(1.89f, 1.89f, 0f, false, false, 1.2f, 1.2f)
                lineToRelative(0.94f, 0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0f, 0.68f)
                lineToRelative(-0.92f, 0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.2f, 1.2f)
                lineToRelative(-0.3f, 0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, -0.68f, 0f)
                lineToRelative(-0.3f, -0.92f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.2f, -1.2f)
                lineToRelative(-0.92f, -0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0f, -0.68f)
                lineToRelative(0.92f, -0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.18f, -1.2f)
                lineToRelative(0.3f, -0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0.68f, 0f)
                close()
                moveTo(5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(3f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                horizontalLineToRelative(4.89f)
                curveToRelative(-0.3f, 0.3f, -0.39f, 0.74f, -0.39f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _FlowSparkle16!!
    }

@Suppress("ObjectPropertyName")
private var _FlowSparkle16: ImageVector? = null
