package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlowSparkle16: ImageVector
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
                moveTo(2f, 3.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 3.25f)
                close()
                moveToRelative(11.62f, 6.91f)
                lineToRelative(-0.3f, -0.92f)
                arcToRelative(0.37f, 0.37f, 0f, false, false, -0.34f, -0.24f)
                curveToRelative(-0.15f, 0f, -0.3f, 0.1f, -0.34f, 0.24f)
                lineToRelative(-0.3f, 0.92f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.18f, 1.2f)
                lineToRelative(-0.92f, 0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0f, 0.68f)
                lineToRelative(0.92f, 0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 1.2f, 1.2f)
                lineToRelative(0.3f, 0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0.68f, 0f)
                lineToRelative(0.3f, -0.92f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, 1.2f, -1.2f)
                lineToRelative(0.92f, -0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0f, -0.68f)
                lineToRelative(-0.94f, -0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.2f, -1.2f)
                close()
                moveTo(6.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                horizontalLineToRelative(4.1f)
                arcToRelative(1.34f, 1.34f, 0f, false, true, 0.34f, -1.5f)
                horizontalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(6.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, -5.5f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _FlowSparkle16!!
    }

@Suppress("ObjectPropertyName")
private var _FlowSparkle16: ImageVector? = null
