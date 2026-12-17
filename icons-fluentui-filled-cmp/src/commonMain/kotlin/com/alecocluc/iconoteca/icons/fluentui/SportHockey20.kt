package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportHockey20: ImageVector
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
                moveToRelative(2.52f, 3.52f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.98f, -0.16f)
                arcToRelative(10.9f, 10.9f, 0f, false, true, -3.05f, 5.9f)
                arcToRelative(10.32f, 10.32f, 0f, false, true, -4.1f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.28f, 0.96f)
                curveToRelative(1.25f, -0.36f, 3f, -1.38f, 4.53f, -2.96f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 3.32f, -6.44f)
                close()
            }
        }.build()
        return _SportHockey20!!
    }

@Suppress("ObjectPropertyName")
private var _SportHockey20: ImageVector? = null
