package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookUpLeft24: ImageVector
    get() {
        if (_ArrowHookUpLeft24 != null) {
            return _ArrowHookUpLeft24!!
        }
        _ArrowHookUpLeft24 = ImageVector.Builder(
            name = "ArrowHookUpLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 19.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(14f)
                curveToRelative(1.98f, 0f, 3.5f, -0.82f, 4.52f, -2.07f)
                arcTo(7.05f, 7.05f, 0f, false, false, 20f, 13.5f)
                curveToRelative(0f, -1.58f, -0.48f, -3.2f, -1.48f, -4.43f)
                arcTo(5.63f, 5.63f, 0f, false, false, 14f, 7f)
                horizontalLineTo(7.56f)
                lineToRelative(2.47f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(5.22f, 7.22f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(7.56f, 8.5f)
                horizontalLineTo(14f)
                curveToRelative(1.52f, 0f, 2.62f, 0.61f, 3.36f, 1.52f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, 1.14f, 3.48f)
                curveToRelative(0f, 1.3f, -0.4f, 2.56f, -1.14f, 3.48f)
                arcTo(4.13f, 4.13f, 0f, false, true, 14f, 18.5f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft24: ImageVector? = null
