package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartOff16: ImageVector
    get() {
        if (_HeartOff16 != null) {
            return _HeartOff16!!
        }
        _HeartOff16 = ImageVector.Builder(
            name = "HeartOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.45f, 11.16f)
                lineToRelative(3.7f, 3.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.09f, 3.8f)
                lineToRelative(-0.14f, 0.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(4.72f, 4.7f)
                curveToRelative(0.19f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.08f, -2.08f)
                close()
                moveToRelative(2.6f, -2.6f)
                lineToRelative(-1.18f, 1.19f)
                lineTo(5.1f, 2.99f)
                curveToRelative(0.88f, -0.03f, 1.76f, 0.29f, 2.43f, 0.96f)
                lineTo(8f, 4.4f)
                lineToRelative(0.45f, -0.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.62f, 4.6f)
                close()
            }
        }.build()
        return _HeartOff16!!
    }

@Suppress("ObjectPropertyName")
private var _HeartOff16: ImageVector? = null
