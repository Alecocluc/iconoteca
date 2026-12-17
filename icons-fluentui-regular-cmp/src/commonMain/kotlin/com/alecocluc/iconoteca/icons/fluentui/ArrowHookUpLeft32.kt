package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookUpLeft32: ImageVector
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
                moveTo(11.37f, 6.22f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.41f)
                lineToRelative(-0.06f, 0.08f)
                lineTo(9.4f, 11f)
                horizontalLineTo(19f)
                arcToRelative(7f, 7f, 0f, false, true, 0.36f, 14f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(9.26f)
                arcTo(5f, 5f, 0f, false, false, 19f, 13f)
                horizontalLineTo(9.41f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(5f, -5f)
                lineToRelative(0.08f, -0.08f)
                close()
            }
        }.build()
        return _ArrowHookUpLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpLeft32: ImageVector? = null
