package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownLeft20: ImageVector
    get() {
        if (_ArrowHookDownLeft20 != null) {
            return _ArrowHookDownLeft20!!
        }
        _ArrowHookDownLeft20 = ImageVector.Builder(
            name = "ArrowHookDownLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.59f, 0f, 2.7f, 0.62f, 3.53f, 1.59f)
                curveTo(15.6f, 6.54f, 16f, 7.79f, 16f, 9f)
                curveToRelative(0f, 1.22f, -0.3f, 2.46f, -1.12f, 3.41f)
                arcTo(4.62f, 4.62f, 0f, false, true, 11.25f, 14f)
                horizontalLineTo(6.56f)
                lineToRelative(2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.02f, -1.08f)
                lineToRelative(3.5f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 1.1f)
                lineToRelative(-2.1f, 1.95f)
                horizontalLineToRelative(4.59f)
                curveToRelative(1.16f, 0f, 1.86f, -0.44f, 2.4f, -1.07f)
                curveToRelative(0.55f, -0.64f, 0.85f, -1.52f, 0.85f, -2.43f)
                curveToRelative(0f, -0.9f, -0.3f, -1.79f, -0.85f, -2.43f)
                arcToRelative(2.92f, 2.92f, 0f, false, false, -2.4f, -1.07f)
                horizontalLineToRelative(-4.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 4.75f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft20: ImageVector? = null
