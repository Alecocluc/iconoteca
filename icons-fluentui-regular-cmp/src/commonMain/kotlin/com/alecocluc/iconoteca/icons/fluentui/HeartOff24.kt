package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartOff24: ImageVector
    get() {
        if (_HeartOff24 != null) {
            return _HeartOff24!!
        }
        _HeartOff24 = ImageVector.Builder(
            name = "HeartOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.86f, 1.86f)
                arcToRelative(5.38f, 5.38f, 0f, false, false, -0.5f, 8.04f)
                lineToRelative(7.89f, 7.9f)
                curveToRelative(0.3f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(3.74f, -3.75f)
                lineToRelative(4.45f, 4.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(11.93f, 14.05f)
                lineTo(12f, 19.48f)
                lineToRelative(-7.37f, -7.36f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 0.52f, -5.91f)
                lineTo(15.2f, 16.27f)
                close()
                moveToRelative(4.16f, -4.15f)
                lineToRelative(-2.04f, 2.03f)
                lineToRelative(1.07f, 1.06f)
                lineToRelative(2.03f, -2.03f)
                arcToRelative(5.38f, 5.38f, 0f, true, false, -7.61f, -7.6f)
                lineTo(12f, 6.4f)
                lineToRelative(-0.82f, -0.82f)
                arcTo(5.36f, 5.36f, 0f, false, false, 7.19f, 4f)
                lineToRelative(1.9f, 1.89f)
                curveToRelative(0.36f, 0.18f, 0.71f, 0.43f, 1.03f, 0.74f)
                lineTo(11.46f, 8f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.29f, 1.08f, -0.02f)
                lineToRelative(1.33f, -1.34f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 5.49f, 5.48f)
                close()
            }
        }.build()
        return _HeartOff24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartOff24: ImageVector? = null
