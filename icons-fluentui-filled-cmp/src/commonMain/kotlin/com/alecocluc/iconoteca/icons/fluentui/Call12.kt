package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Call12: ImageVector
    get() {
        if (_Call12 != null) {
            return _Call12!!
        }
        _Call12 = ImageVector.Builder(
            name = "Call12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.97f, 4.49f)
                lineToRelative(-0.83f, 0.74f)
                arcToRelative(4.91f, 4.91f, 0f, false, false, 0.45f, 1.07f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, 0.73f, 0.93f)
                lineToRelative(1.07f, -0.33f)
                curveToRelative(0.6f, -0.19f, 1.25f, 0f, 1.65f, 0.48f)
                lineToRelative(0.61f, 0.72f)
                curveToRelative(0.51f, 0.61f, 0.45f, 1.5f, -0.14f, 2.05f)
                curveToRelative(-1f, 0.9f, -2.52f, 1.21f, -3.67f, 0.3f)
                arcToRelative(10.43f, 10.43f, 0f, false, true, -3.81f, -6.44f)
                curveToRelative(-0.22f, -1.42f, 0.82f, -2.56f, 2.12f, -2.94f)
                curveToRelative(0.77f, -0.24f, 1.6f, 0.16f, 1.88f, 0.9f)
                lineToRelative(0.34f, 0.88f)
                curveToRelative(0.22f, 0.57f, 0.06f, 1.22f, -0.4f, 1.64f)
                close()
            }
        }.build()
        return _Call12!!
    }

@Suppress("ObjectPropertyName")
private var _Call12: ImageVector? = null
