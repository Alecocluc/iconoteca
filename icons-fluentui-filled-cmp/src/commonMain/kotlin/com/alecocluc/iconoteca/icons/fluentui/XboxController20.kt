package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.XboxController20: ImageVector
    get() {
        if (_XboxController20 != null) {
            return _XboxController20!!
        }
        _XboxController20 = ImageVector.Builder(
            name = "XboxController20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.33f, 4.71f)
                arcToRelative(2.12f, 2.12f, 0f, false, false, -1.35f, -0.17f)
                lineToRelative(-0.9f, 0.17f)
                curveToRelative(-0.7f, 0.14f, -1.32f, 0.6f, -1.66f, 1.25f)
                curveToRelative(-1.1f, 2.16f, -1.94f, 3.93f, -2.27f, 5.43f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 0.82f, 4.06f)
                curveToRelative(0.66f, 0.82f, 1.8f, 0.65f, 2.4f, -0.02f)
                lineTo(6.9f, 13.7f)
                arcTo(2f, 2f, 0f, false, true, 8.4f, 13f)
                horizontalLineToRelative(3.2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.51f, 0.7f)
                lineToRelative(1.51f, 1.73f)
                curveToRelative(0.6f, 0.67f, 1.75f, 0.84f, 2.4f, 0.02f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 0.82f, -4.06f)
                curveToRelative(-0.32f, -1.5f, -1.16f, -3.27f, -2.27f, -5.43f)
                arcToRelative(2.37f, 2.37f, 0f, false, false, -1.66f, -1.25f)
                lineToRelative(-0.9f, -0.17f)
                arcToRelative(2.12f, 2.12f, 0f, false, false, -1.35f, 0.17f)
                lineToRelative(-0.06f, 0.03f)
                curveToRelative(-0.32f, 0.17f, -0.67f, 0.26f, -1.01f, 0.26f)
                horizontalLineTo(9.4f)
                curveToRelative(-0.35f, 0f, -0.7f, -0.1f, -1.02f, -0.26f)
                lineToRelative(-0.06f, -0.03f)
                close()
                moveTo(10f, 8.5f)
                arcTo(0.75f, 0.75f, 0f, true, true, 10f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _XboxController20!!
    }

@Suppress("ObjectPropertyName")
private var _XboxController20: ImageVector? = null
