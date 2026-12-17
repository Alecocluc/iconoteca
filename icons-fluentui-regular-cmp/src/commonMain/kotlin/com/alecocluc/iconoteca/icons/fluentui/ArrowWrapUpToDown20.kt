package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowWrapUpToDown20: ImageVector
    get() {
        if (_ArrowWrapUpToDown20 != null) {
            return _ArrowWrapUpToDown20!!
        }
        _ArrowWrapUpToDown20 = ImageVector.Builder(
            name = "ArrowWrapUpToDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(10.3f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-0.65f, 0.64f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _ArrowWrapUpToDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrapUpToDown20: ImageVector? = null
