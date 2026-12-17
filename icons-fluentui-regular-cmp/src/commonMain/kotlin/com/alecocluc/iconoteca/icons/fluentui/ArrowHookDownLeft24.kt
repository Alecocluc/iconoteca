package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownLeft24: ImageVector
    get() {
        if (_ArrowHookDownLeft24 != null) {
            return _ArrowHookDownLeft24!!
        }
        _ArrowHookDownLeft24 = ImageVector.Builder(
            name = "ArrowHookDownLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(14f)
                curveToRelative(1.98f, 0f, 3.5f, 0.82f, 4.52f, 2.07f)
                arcTo(7.05f, 7.05f, 0f, false, true, 20f, 10.5f)
                curveToRelative(0f, 1.58f, -0.48f, 3.2f, -1.48f, 4.43f)
                arcTo(5.63f, 5.63f, 0f, false, true, 14f, 17f)
                horizontalLineTo(7.56f)
                lineToRelative(2.47f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.75f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3.75f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(7.56f, 15.5f)
                horizontalLineTo(14f)
                curveToRelative(1.52f, 0f, 2.62f, -0.61f, 3.36f, -1.52f)
                arcToRelative(5.56f, 5.56f, 0f, false, false, 1.14f, -3.48f)
                curveToRelative(0f, -1.3f, -0.4f, -2.56f, -1.14f, -3.48f)
                arcTo(4.13f, 4.13f, 0f, false, false, 14f, 5.5f)
                horizontalLineTo(7.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 4.75f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft24: ImageVector? = null
