package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowRedo32: ImageVector
    get() {
        if (_ArrowRedo32 != null) {
            return _ArrowRedo32!!
        }
        _ArrowRedo32 = ImageVector.Builder(
            name = "ArrowRedo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10.79f)
                lineToRelative(-9.07f, -9.07f)
                arcToRelative(6.57f, 6.57f, 0f, true, false, -9.3f, 9.3f)
                lineToRelative(12.93f, 12.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(6.21f, 15.93f)
                arcToRelative(7.57f, 7.57f, 0f, false, true, 10.7f, -10.7f)
                lineTo(26f, 14.28f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _ArrowRedo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo32: ImageVector? = null
