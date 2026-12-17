package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneOff20: ImageVector
    get() {
        if (_MegaphoneOff20 != null) {
            return _MegaphoneOff20!!
        }
        _MegaphoneOff20 = ImageVector.Builder(
            name = "MegaphoneOff20",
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
                lineTo(5.48f, 6.2f)
                lineToRelative(-2.37f, 0.63f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 8.27f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.65f, 0.41f, 1.23f, 1.03f, 1.43f)
                lineToRelative(1.97f, 0.66f)
                verticalLineToRelative(0.89f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.27f, 1.2f)
                lineToRelative(4.46f, 1.49f)
                lineToRelative(1.42f, 1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(11.3f, 12.7f)
                lineToRelative(-10.8f, -3.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.47f)
                verticalLineTo(8.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, -0.48f)
                lineTo(6.3f, 7f)
                lineToRelative(7.85f, 7.86f)
                close()
                moveToRelative(-3.83f, -0.22f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6f, 13.75f)
                verticalLineToRelative(-0.56f)
                lineToRelative(4.32f, 1.44f)
                close()
                moveTo(17f, 4.8f)
                verticalLineToRelative(10.08f)
                lineToRelative(0.86f, 0.86f)
                curveToRelative(0.1f, -0.19f, 0.14f, -0.4f, 0.14f, -0.63f)
                verticalLineTo(4.81f)
                curveToRelative(0f, -1f, -0.93f, -1.71f, -1.89f, -1.46f)
                lineTo(7.71f, 5.6f)
                lineToRelative(0.82f, 0.82f)
                lineToRelative(7.84f, -2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.5f)
                close()
            }
        }.build()
        return _MegaphoneOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneOff20: ImageVector? = null
