package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartCircle16: ImageVector
    get() {
        if (_HeartCircle16 != null) {
            return _HeartCircle16!!
        }
        _HeartCircle16 = ImageVector.Builder(
            name = "HeartCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8f, 7f)
                lineToRelative(-0.42f, -0.5f)
                arcTo(1.46f, 1.46f, 0f, true, false, 5.42f, 8.5f)
                lineToRelative(2.4f, 2.44f)
                curveToRelative(0.1f, 0.1f, 0.26f, 0.1f, 0.36f, 0f)
                lineToRelative(2.4f, -2.44f)
                arcTo(1.46f, 1.46f, 0f, true, false, 8.42f, 6.5f)
                lineTo(8f, 7f)
                close()
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 8f, 3f)
                close()
            }
        }.build()
        return _HeartCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCircle16: ImageVector? = null
