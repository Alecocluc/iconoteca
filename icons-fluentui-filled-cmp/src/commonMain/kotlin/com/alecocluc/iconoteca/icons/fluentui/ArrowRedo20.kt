package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRedo20: ImageVector
    get() {
        if (_ArrowRedo20 != null) {
            return _ArrowRedo20!!
        }
        _ArrowRedo20 = ImageVector.Builder(
            name = "ArrowRedo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.14f, 6.5f)
                horizontalLineToRelative(-2.39f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(4.4f)
                curveToRelative(0.47f, 0f, 0.85f, -0.38f, 0.85f, -0.85f)
                verticalLineToRelative(-4.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(5.7f)
                lineToRelative(-3.06f, -2.66f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -6.88f, 7.92f)
                lineToRelative(8.17f, 7.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.98f, -1.13f)
                lineToRelative(-8.17f, -7.1f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 4.92f, -5.66f)
                lineToRelative(2.68f, 2.33f)
                close()
            }
        }.build()
        return _ArrowRedo20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo20: ImageVector? = null
