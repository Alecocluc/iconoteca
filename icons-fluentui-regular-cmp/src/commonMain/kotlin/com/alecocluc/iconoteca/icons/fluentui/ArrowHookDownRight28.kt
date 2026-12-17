package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownRight28: ImageVector
    get() {
        if (_ArrowHookDownRight28 != null) {
            return _ArrowHookDownRight28!!
        }
        _ArrowHookDownRight28 = ImageVector.Builder(
            name = "ArrowHookDownRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.84f, 8.02f)
                arcTo(7.46f, 7.46f, 0f, false, true, 12.25f, 6f)
                horizontalLineToRelative(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-1.99f, 0f, -3.43f, 0.66f, -4.35f, 1.58f)
                arcToRelative(4.81f, 4.81f, 0f, false, false, -1.4f, 3.42f)
                curveToRelative(0f, 1.25f, 0.47f, 2.5f, 1.4f, 3.42f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 4.35f, 1.58f)
                horizontalLineToRelative(8.19f)
                lineToRelative(-3.22f, -3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(20.44f, 19f)
                horizontalLineToRelative(-8.19f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -5.41f, -2.02f)
                arcTo(6.31f, 6.31f, 0f, false, true, 5f, 12.5f)
                curveToRelative(0f, -1.62f, 0.6f, -3.26f, 1.84f, -4.48f)
                close()
            }
        }.build()
        return _ArrowHookDownRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight28: ImageVector? = null
