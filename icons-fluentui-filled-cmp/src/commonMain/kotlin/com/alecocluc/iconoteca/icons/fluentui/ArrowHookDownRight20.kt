package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownRight20: ImageVector
    get() {
        if (_ArrowHookDownRight20 != null) {
            return _ArrowHookDownRight20!!
        }
        _ArrowHookDownRight20 = ImageVector.Builder(
            name = "ArrowHookDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 14f)
                curveToRelative(0.06f, 0f, -0.06f, 0f, 0f, 0f)
                horizontalLineToRelative(4.65f)
                lineToRelative(-2.27f, 2.27f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3.35f, -3.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.21f, -0.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.21f, -0.45f)
                lineToRelative(-3.25f, -3.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.8f, 1.79f)
                horizontalLineTo(9f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
            }
        }.build()
        return _ArrowHookDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight20: ImageVector? = null
