package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookUpRight24: ImageVector
    get() {
        if (_ArrowHookUpRight24 != null) {
            return _ArrowHookUpRight24!!
        }
        _ArrowHookUpRight24 = ImageVector.Builder(
            name = "ArrowHookUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 18.5f)
                horizontalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(10.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -13f)
                horizontalLineToRelative(5.95f)
                lineToRelative(-2.62f, -2.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(3.89f, 3.88f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.23f, 0.2f, 0.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.21f, 0.74f)
                lineToRelative(-3.88f, 3.88f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.6f, -2.61f)
                horizontalLineTo(10.5f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
            }
        }.build()
        return _ArrowHookUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpRight24: ImageVector? = null
