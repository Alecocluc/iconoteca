package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayCircle16: ImageVector
    get() {
        if (_PlayCircle16 != null) {
            return _PlayCircle16!!
        }
        _PlayCircle16 = ImageVector.Builder(
            name = "PlayCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveTo(6f, 6.25f)
                curveToRelative(0f, -0.58f, 0.63f, -0.94f, 1.13f, -0.65f)
                lineToRelative(3f, 1.75f)
                curveToRelative(0.5f, 0.3f, 0.5f, 1f, 0f, 1.3f)
                lineToRelative(-3f, 1.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 9.75f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PlayCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle16: ImageVector? = null
