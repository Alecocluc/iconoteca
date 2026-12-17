package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartOff24: ImageVector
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
                moveToRelative(17.15f, 10.96f)
                lineTo(18.4f, 15.2f)
                lineTo(7.19f, 4.01f)
                arcToRelative(5.36f, 5.36f, 0f, false, true, 3.99f, 1.57f)
                lineToRelative(0.82f, 0.82f)
                lineToRelative(0.82f, -0.82f)
                arcToRelative(5.38f, 5.38f, 0f, false, true, 7.61f, 7.6f)
                close()
            }
        }.build()
        return _HeartOff24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartOff24: ImageVector? = null
