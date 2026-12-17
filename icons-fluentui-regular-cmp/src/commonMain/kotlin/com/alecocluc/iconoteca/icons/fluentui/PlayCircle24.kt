package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayCircle24: ImageVector
    get() {
        if (_PlayCircle24 != null) {
            return _PlayCircle24!!
        }
        _PlayCircle24 = ImageVector.Builder(
            name = "PlayCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.86f, 8.15f)
                arcTo(1.25f, 1.25f, 0f, false, false, 9f, 9.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.95f, 1.02f, 1.56f, 1.86f, 1.1f)
                lineToRelative(5.75f, -3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.3f)
                lineToRelative(-5.75f, -3.2f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _PlayCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle24: ImageVector? = null
