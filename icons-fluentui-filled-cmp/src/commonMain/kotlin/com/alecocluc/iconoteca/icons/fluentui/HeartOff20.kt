package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartOff20: ImageVector
    get() {
        if (_HeartOff20 != null) {
            return _HeartOff20!!
        }
        _HeartOff20 = ImageVector.Builder(
            name = "HeartOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.27f, 1.27f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -0.14f, 6.34f)
                lineToRelative(6.27f, 6.34f)
                curveToRelative(0.26f, 0.27f, 0.69f, 0.27f, 0.95f, 0f)
                lineTo(13.28f, 14f)
                lineToRelative(3.87f, 3.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(13.9f, 8.35f)
                lineToRelative(-2.06f, 2.07f)
                lineToRelative(-9.44f, -9.44f)
                arcTo(4.32f, 4.32f, 0f, false, true, 9.4f, 4.3f)
                lineToRelative(0.6f, 0.61f)
                lineToRelative(0.6f, -0.6f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 6.13f, 0.01f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 0.02f, 6.19f)
                close()
            }
        }.build()
        return _HeartOff20!!
    }

@Suppress("ObjectPropertyName")
private var _HeartOff20: ImageVector? = null
