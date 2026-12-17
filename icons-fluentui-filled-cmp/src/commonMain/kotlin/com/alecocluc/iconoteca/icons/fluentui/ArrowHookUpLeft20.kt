package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookUpLeft20: ImageVector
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
                moveTo(6f, 15.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, 3.53f, -1.59f)
                arcTo(5.24f, 5.24f, 0f, false, false, 16f, 11f)
                curveToRelative(0f, -1.22f, -0.3f, -2.46f, -1.12f, -3.41f)
                arcTo(4.62f, 4.62f, 0f, false, false, 11.25f, 6f)
                horizontalLineTo(6.56f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.02f, 1.08f)
                lineToRelative(3.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.02f, -1.1f)
                lineTo(6.66f, 7.5f)
                horizontalLineToRelative(4.59f)
                curveToRelative(1.16f, 0f, 1.86f, 0.44f, 2.4f, 1.07f)
                curveToRelative(0.55f, 0.64f, 0.85f, 1.52f, 0.85f, 2.43f)
                curveToRelative(0f, 0.9f, -0.3f, 1.79f, -0.85f, 2.43f)
                arcToRelative(2.92f, 2.92f, 0f, false, true, -2.4f, 1.07f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft20: ImageVector? = null
