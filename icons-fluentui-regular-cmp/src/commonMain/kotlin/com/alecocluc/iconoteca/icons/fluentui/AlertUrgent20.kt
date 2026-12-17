package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertUrgent20: ImageVector
    get() {
        if (_AlertUrgent20 != null) {
            return _AlertUrgent20!!
        }
        _AlertUrgent20 = ImageVector.Builder(
            name = "AlertUrgent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.26f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.52f, 0.85f)
                curveTo(15f, 4.31f, 16.86f, 6.34f, 17f, 10.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.04f)
                curveToRelative(-0.16f, -4.1f, -2.28f, -6.4f, -4.74f, -7.9f)
                close()
                moveTo(12.1f, 4.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, -0.14f)
                arcToRelative(6.17f, 6.17f, 0f, false, true, 2.91f, 4.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.13f, 0f, -0.26f, -0.02f, -0.39f)
                arcToRelative(5.17f, 5.17f, 0f, false, false, -2.45f, -3.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.13f, -0.7f)
                close()
                moveToRelative(-7.01f, 0.7f)
                arcToRelative(5.16f, 5.16f, 0f, false, false, -2.61f, 6.82f)
                lineTo(3.69f, 15f)
                lineToRelative(0.09f, 2.32f)
                curveToRelative(0.02f, 0.53f, 0.57f, 0.87f, 1.05f, 0.65f)
                lineToRelative(9.73f, -4.33f)
                curveToRelative(0.49f, -0.21f, 0.6f, -0.85f, 0.22f, -1.22f)
                lineTo(13.1f, 10.8f)
                lineTo(11.9f, 8.05f)
                arcToRelative(5.16f, 5.16f, 0f, false, false, -6.81f, -2.61f)
                close()
                moveToRelative(-1.7f, 6.41f)
                arcToRelative(4.16f, 4.16f, 0f, false, true, 7.6f, -3.38f)
                lineToRelative(1.3f, 2.92f)
                lineToRelative(1.54f, 1.5f)
                lineToRelative(-9.06f, 4.03f)
                lineToRelative(-0.08f, -2.14f)
                lineToRelative(-1.3f, -2.93f)
                close()
                moveToRelative(7.3f, 6.04f)
                curveToRelative(-0.68f, 0.3f, -1.46f, 0.05f, -1.85f, -0.54f)
                lineToRelative(2.68f, -1.2f)
                curveToRelative(0.19f, 0.7f, -0.16f, 1.44f, -0.83f, 1.74f)
                close()
            }
        }.build()
        return _AlertUrgent20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent20: ImageVector? = null
