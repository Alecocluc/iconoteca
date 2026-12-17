package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDown32: ImageVector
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
                moveTo(16f, 3f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(20.54f)
                lineToRelative(7.63f, -7.44f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.74f, 1.8f)
                lineToRelative(-9.74f, 9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.39f, 0.25f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.35f, -0.26f)
                lineToRelative(-9.74f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.74f, -1.79f)
                lineToRelative(7.63f, 7.44f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _ArrowDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown32: ImageVector? = null
