package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowHookUpLeft32: ImageVector
    get() {
        if (_ArrowHookUpLeft32 != null) {
            return _ArrowHookUpLeft32!!
        }
        _ArrowHookUpLeft32 = ImageVector.Builder(
            name = "ArrowHookUpLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.85f, 5.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(7.71f, 11f)
                horizontalLineTo(19f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(19f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(7.7f)
                lineToRelative(5.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-6f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(6f, -6f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft32: ImageVector? = null
