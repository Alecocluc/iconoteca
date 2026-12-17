package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartOff20: ImageVector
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
                moveToRelative(9.73f, 11.13f)
                lineToRelative(-2.55f, 2.58f)
                lineToRelative(-6.04f, -6.1f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 0.14f, -4.93f)
                lineToRelative(8.45f, 8.45f)
                close()
                moveToRelative(3.45f, -3.48f)
                lineToRelative(-2.05f, 2.06f)
                lineToRelative(0.71f, 0.7f)
                lineToRelative(2.05f, -2.06f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -0.02f, -6.19f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6.13f, -0.01f)
                lineToRelative(-0.6f, 0.6f)
                lineToRelative(-0.6f, -0.61f)
                arcToRelative(4.32f, 4.32f, 0f, false, false, -4.14f, -1.16f)
                lineToRelative(0.88f, 0.88f)
                curveToRelative(0.91f, -0.06f, 1.84f, 0.27f, 2.55f, 0.98f)
                lineToRelative(0.96f, 0.97f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                lineTo(11.3f, 5f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 4.71f, 0.02f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 0.02f, 4.78f)
                close()
            }
        }.build()
        return _HeartOff20!!
    }

@Suppress("ObjectPropertyName")
private var _HeartOff20: ImageVector? = null
