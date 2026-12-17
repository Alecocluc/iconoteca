package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookUpLeft20: ImageVector
    get() {
        if (_ArrowHookUpLeft20 != null) {
            return _ArrowHookUpLeft20!!
        }
        _ArrowHookUpLeft20 = ImageVector.Builder(
            name = "ArrowHookUpLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 15.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(11f)
                curveToRelative(1.64f, 0f, 2.9f, -0.62f, 3.75f, -1.57f)
                arcTo(5.16f, 5.16f, 0f, false, false, 16f, 11f)
                curveToRelative(0f, -1.23f, -0.41f, -2.48f, -1.25f, -3.43f)
                arcTo(4.85f, 4.85f, 0f, false, false, 11f, 6f)
                horizontalLineTo(5.7f)
                lineToRelative(2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(5.71f, 7f)
                horizontalLineTo(11f)
                curveToRelative(1.36f, 0f, 2.35f, 0.5f, 3f, 1.24f)
                curveToRelative(0.66f, 0.74f, 1f, 1.74f, 1f, 2.76f)
                curveToRelative(0f, 1.02f, -0.34f, 2.02f, -1f, 2.76f)
                arcTo(3.86f, 3.86f, 0f, false, true, 11f, 15f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft20: ImageVector? = null
