package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretDown24: ImageVector
    get() {
        if (_CaretDown24 != null) {
            return _CaretDown24!!
        }
        _CaretDown24 = ImageVector.Builder(
            name = "CaretDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.16f, 10.07f)
                curveTo(4.46f, 9.27f, 5.03f, 8f, 6.1f, 8f)
                horizontalLineToRelative(11.8f)
                curveToRelative(1.07f, 0f, 1.65f, 1.26f, 0.94f, 2.07f)
                lineToRelative(-5.52f, 6.31f)
                curveToRelative(-0.7f, 0.8f, -1.94f, 0.8f, -2.64f, 0f)
                lineToRelative(-5.52f, -6.3f)
                close()
                moveToRelative(1.5f, -0.57f)
                lineToRelative(5.15f, 5.9f)
                curveToRelative(0.1f, 0.11f, 0.28f, 0.11f, 0.38f, 0f)
                lineToRelative(5.16f, -5.9f)
                horizontalLineTo(6.65f)
                close()
            }
        }.build()
        return _CaretDown24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown24: ImageVector? = null
