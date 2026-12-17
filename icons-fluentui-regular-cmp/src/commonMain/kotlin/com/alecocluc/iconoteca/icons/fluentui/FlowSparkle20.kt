package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlowSparkle20: ImageVector
    get() {
        if (_FlowSparkle20 != null) {
            return _FlowSparkle20!!
        }
        _FlowSparkle20 = ImageVector.Builder(
            name = "FlowSparkle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(12.88f, 6.78f)
                lineToRelative(0.35f, 1.07f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.4f, 1.4f)
                lineToRelative(1.09f, 0.35f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, 0.8f)
                lineToRelative(-1.07f, 0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(-0.35f, 1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.8f, 0f)
                lineToRelative(-0.35f, -1.07f)
                arcToRelative(2.22f, 2.22f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-1.07f, -0.35f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, -0.8f)
                lineToRelative(1.07f, -0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.38f, -1.4f)
                lineToRelative(0.35f, -1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0.8f, 0f)
                close()
                moveTo(8f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(6f, -0.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(5.1f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -0.01f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _FlowSparkle20!!
    }

@Suppress("ObjectPropertyName")
private var _FlowSparkle20: ImageVector? = null
