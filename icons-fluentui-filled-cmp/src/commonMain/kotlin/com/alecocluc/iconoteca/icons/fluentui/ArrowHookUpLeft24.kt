package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookUpLeft24: ImageVector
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
                moveTo(7f, 19f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(2.24f, 0f, 4.01f, -0.78f, 5.22f, -2.02f)
                arcTo(6.42f, 6.42f, 0f, false, false, 20f, 13.5f)
                curveToRelative(0f, -1.61f, -0.59f, -3.24f, -1.78f, -4.48f)
                arcTo(7.06f, 7.06f, 0f, false, false, 13f, 7f)
                horizontalLineTo(8.41f)
                lineToRelative(2.05f, -2.04f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineTo(5.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(3.75f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineTo(8.4f, 9f)
                horizontalLineTo(13f)
                curveToRelative(1.76f, 0f, 2.99f, 0.6f, 3.78f, 1.41f)
                curveToRelative(0.8f, 0.83f, 1.22f, 1.95f, 1.22f, 3.09f)
                reflectiveCurveToRelative(-0.41f, 2.26f, -1.22f, 3.09f)
                arcTo(5.07f, 5.07f, 0f, false, true, 13f, 18f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft24: ImageVector? = null
