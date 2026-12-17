package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise24: ImageVector
    get() {
        if (_ArrowClockwise24 != null) {
            return _ArrowClockwise24!!
        }
        _ArrowClockwise24 = ImageVector.Builder(
            name = "ArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 7.42f, 6.4f)
                curveToRelative(-0.07f, -0.46f, 0.26f, -0.9f, 0.72f, -0.9f)
                curveToRelative(0.37f, 0f, 0.7f, 0.26f, 0.76f, 0.62f)
                arcTo(9f, 9f, 0f, true, true, 18f, 5.3f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.35f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, -5.1f, -2f)
                close()
            }
        }.build()
        return _ArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise24: ImageVector? = null
