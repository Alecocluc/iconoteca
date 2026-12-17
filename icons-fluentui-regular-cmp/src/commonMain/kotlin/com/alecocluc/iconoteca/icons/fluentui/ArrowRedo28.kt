package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRedo28: ImageVector
    get() {
        if (_ArrowRedo28 != null) {
            return _ArrowRedo28!!
        }
        _ArrowRedo28 = ImageVector.Builder(
            name = "ArrowRedo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.13f, 4.65f)
                arcToRelative(6.26f, 6.26f, 0f, false, true, 8.03f, 0.65f)
                lineToRelative(6.27f, 6.2f)
                horizontalLineToRelative(-7.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.7f)
                lineToRelative(-6.28f, -6.21f)
                arcTo(7.76f, 7.76f, 0f, true, false, 5.44f, 15.4f)
                lineTo(16.5f, 25.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.02f, -1.1f)
                lineTo(6.47f, 14.31f)
                arcToRelative(6.26f, 6.26f, 0f, false, true, 0.66f, -9.66f)
                close()
            }
        }.build()
        return _ArrowRedo28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo28: ImageVector? = null
