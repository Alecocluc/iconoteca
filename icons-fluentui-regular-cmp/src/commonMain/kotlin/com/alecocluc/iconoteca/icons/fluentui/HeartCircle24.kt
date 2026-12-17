package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartCircle24: ImageVector
    get() {
        if (_HeartCircle24 != null) {
            return _HeartCircle24!!
        }
        _HeartCircle24 = ImageVector.Builder(
            name = "HeartCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.7f, 16.86f)
                lineToRelative(-4.11f, -4.8f)
                arcToRelative(2.46f, 2.46f, 0f, false, true, 3.58f, -3.36f)
                lineToRelative(0.83f, 0.8f)
                lineToRelative(0.83f, -0.8f)
                arcToRelative(2.46f, 2.46f, 0f, false, true, 3.58f, 3.36f)
                lineToRelative(-4.1f, 4.8f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.61f, 0f)
                close()
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 17f, 0f)
                close()
            }
        }.build()
        return _HeartCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCircle24: ImageVector? = null
