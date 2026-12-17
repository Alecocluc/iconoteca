package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownLeft16: ImageVector
    get() {
        if (_ArrowHookDownLeft16 != null) {
            return _ArrowHookDownLeft16!!
        }
        _ArrowHookDownLeft16 = ImageVector.Builder(
            name = "ArrowHookDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                curveToRelative(1.18f, 0f, 2.13f, 0.41f, 2.79f, 1.09f)
                curveToRelative(0.65f, 0.66f, 0.96f, 1.54f, 0.96f, 2.41f)
                curveToRelative(0f, 0.87f, -0.31f, 1.75f, -0.96f, 2.41f)
                arcTo(3.78f, 3.78f, 0f, false, true, 8.75f, 11f)
                horizontalLineTo(5.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-0.72f, 0.72f)
                horizontalLineToRelative(3.19f)
                curveToRelative(0.82f, 0f, 1.37f, -0.28f, 1.71f, -0.63f)
                curveToRelative(0.35f, -0.37f, 0.54f, -0.86f, 0.54f, -1.37f)
                curveToRelative(0f, -0.5f, -0.19f, -1f, -0.54f, -1.37f)
                curveToRelative(-0.34f, -0.35f, -0.9f, -0.63f, -1.71f, -0.63f)
                horizontalLineToRelative(-3f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 4.75f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft16: ImageVector? = null
