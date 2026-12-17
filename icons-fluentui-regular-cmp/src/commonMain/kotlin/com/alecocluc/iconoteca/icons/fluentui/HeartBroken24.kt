package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartBroken24: ImageVector
    get() {
        if (_HeartBroken24 != null) {
            return _HeartBroken24!!
        }
        _HeartBroken24 = ImageVector.Builder(
            name = "HeartBroken24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 5.75f)
                lineToRelative(0.82f, -0.82f)
                arcToRelative(5.38f, 5.38f, 0f, false, true, 7.61f, 7.6f)
                lineToRelative(-7.9f, 7.9f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-7.9f, -7.9f)
                arcToRelative(5.37f, 5.37f, 0f, true, true, 7.6f, -7.6f)
                lineToRelative(0.83f, 0.82f)
                close()
                moveToRelative(0f, 13.09f)
                lineToRelative(7.37f, -7.37f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -5.3f, -5.66f)
                lineToRelative(-1f, 1f)
                lineToRelative(-0.52f, 0.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, 0.07f)
                lineToRelative(-1.23f, 1.23f)
                lineToRelative(2.8f, 2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.01f, 1.07f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.96f, -1.96f)
                lineToRelative(-2.8f, -2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.01f, -1.07f)
                lineToRelative(1.32f, -1.3f)
                lineToRelative(-0.82f, -0.83f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -5.48f, 5.48f)
                lineTo(12f, 18.84f)
                close()
            }
        }.build()
        return _HeartBroken24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken24: ImageVector? = null
