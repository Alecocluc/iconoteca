package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SportHockey20: ImageVector
    get() {
        if (_SportHockey20 != null) {
            return _SportHockey20!!
        }
        _SportHockey20 = ImageVector.Builder(
            name = "SportHockey20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.97f, 2.06f)
                arcToRelative(3.7f, 3.7f, 0f, false, true, 3.45f, 1.3f)
                lineToRelative(1.71f, 1.93f)
                curveToRelative(0.75f, 0.84f, 1.08f, 2.02f, 0.73f, 3.13f)
                curveToRelative(-2.1f, 6.7f, -7.03f, 9.08f, -10.19f, 9.55f)
                curveToRelative(-0.9f, 0.14f, -1.76f, -0.22f, -2.39f, -0.78f)
                lineToRelative(-1.8f, -1.6f)
                arcTo(4.07f, 4.07f, 0f, false, true, 2.2f, 11.2f)
                curveToRelative(2.12f, -5.99f, 6.46f, -8.47f, 9.76f, -9.15f)
                close()
                moveToRelative(2.7f, 1.97f)
                curveToRelative(-0.68f, -0.76f, -1.6f, -1.17f, -2.5f, -0.99f)
                curveToRelative(-3f, 0.61f, -7.03f, 2.89f, -9.02f, 8.5f)
                curveToRelative(-0.4f, 1.15f, 0.02f, 2.44f, 0.98f, 3.3f)
                lineToRelative(1.82f, 1.6f)
                curveToRelative(0.46f, 0.41f, 1.03f, 0.63f, 1.57f, 0.54f)
                curveToRelative(2.85f, -0.42f, 7.41f, -2.57f, 9.39f, -8.86f)
                curveToRelative(0.23f, -0.73f, 0.02f, -1.55f, -0.53f, -2.16f)
                lineToRelative(-1.71f, -1.93f)
                close()
                moveToRelative(-0.6f, 0.98f)
                curveToRelative(0.28f, 0.04f, 0.47f, 0.3f, 0.42f, 0.57f)
                arcToRelative(11.89f, 11.89f, 0f, false, true, -3.32f, 6.44f)
                arcToRelative(11.28f, 11.28f, 0f, false, true, -4.53f, 2.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.28f, -0.96f)
                curveToRelative(1.05f, -0.3f, 2.66f, -1.22f, 4.1f, -2.7f)
                arcToRelative(10.9f, 10.9f, 0f, false, false, 3.05f, -5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.57f, -0.41f)
                close()
            }
        }.build()
        return _SportHockey20!!
    }

@Suppress("ObjectPropertyName")
private var _SportHockey20: ImageVector? = null
