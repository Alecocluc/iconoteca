package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownLeft28: ImageVector
    get() {
        if (_ArrowHookDownLeft28 != null) {
            return _ArrowHookDownLeft28!!
        }
        _ArrowHookDownLeft28 = ImageVector.Builder(
            name = "ArrowHookDownLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7f)
                curveToRelative(2.34f, 0f, 4.26f, 0.78f, 5.5f, 2.02f)
                arcTo(6.22f, 6.22f, 0f, false, true, 23f, 12.5f)
                curveToRelative(0f, 1.62f, -0.52f, 3.26f, -1.75f, 4.48f)
                arcToRelative(7.69f, 7.69f, 0f, false, true, -5.5f, 2.02f)
                horizontalLineTo(7.56f)
                lineToRelative(3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(7.56f, 17.5f)
                horizontalLineToRelative(8.19f)
                curveToRelative(1.99f, 0f, 3.43f, -0.66f, 4.35f, -1.58f)
                arcToRelative(4.81f, 4.81f, 0f, false, false, 1.4f, -3.42f)
                curveToRelative(0f, -1.25f, -0.47f, -2.5f, -1.4f, -3.42f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -4.35f, -1.58f)
                horizontalLineToRelative(-7f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 6.75f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft28: ImageVector? = null
