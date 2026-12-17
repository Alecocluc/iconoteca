package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowDown32: ImageVector
    get() {
        if (_ArrowDown32 != null) {
            return _ArrowDown32!!
        }
        _ArrowDown32 = ImageVector.Builder(
            name = "ArrowDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(23.83f)
                lineToRelative(-9.66f, -9.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, 0.73f)
                lineToRelative(10.5f, 10f)
                curveToRelative(0.19f, 0.19f, 0.5f, 0.19f, 0.68f, 0f)
                lineToRelative(10.5f, -10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, -0.72f)
                lineToRelative(-9.66f, 9.2f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _ArrowDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown32: ImageVector? = null
