package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownRight16: ImageVector
    get() {
        if (_ArrowHookDownRight16 != null) {
            return _ArrowHookDownRight16!!
        }
        _ArrowHookDownRight16 = ImageVector.Builder(
            name = "ArrowHookDownRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.46f, 5.09f)
                arcTo(3.78f, 3.78f, 0f, false, true, 7.25f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.82f, 0f, -1.37f, 0.28f, -1.71f, 0.63f)
                curveTo(5.19f, 6.5f, 5f, 7f, 5f, 7.5f)
                curveToRelative(0f, 0.5f, 0.19f, 1f, 0.54f, 1.37f)
                curveToRelative(0.34f, 0.35f, 0.9f, 0.63f, 1.71f, 0.63f)
                horizontalLineToRelative(3.19f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineTo(7.25f)
                arcToRelative(3.78f, 3.78f, 0f, false, true, -2.79f, -1.09f)
                arcTo(3.46f, 3.46f, 0f, false, true, 3.5f, 7.5f)
                curveToRelative(0f, -0.87f, 0.31f, -1.75f, 0.96f, -2.41f)
                close()
            }
        }.build()
        return _ArrowHookDownRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight16: ImageVector? = null
