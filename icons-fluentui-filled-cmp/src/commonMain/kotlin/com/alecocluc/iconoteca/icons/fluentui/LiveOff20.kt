package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LiveOff20: ImageVector
    get() {
        if (_LiveOff20 != null) {
            return _LiveOff20!!
        }
        _LiveOff20 = ImageVector.Builder(
            name = "LiveOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.27f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-6.79f, -6.78f)
                curveToRelative(-0.11f, 0.04f, -0.23f, 0.06f, -0.36f, 0.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.2f, -1.62f)
                lineTo(7.14f, 7.97f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.38f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.07f)
                arcToRelative(5f, 5f, 0f, false, true, -0.39f, -6.64f)
                lineTo(5.01f, 5.84f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0.4f, 8.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 1.06f)
                arcToRelative(8f, 8f, 0f, false, true, -0.4f, -10.89f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(14.6f, 4.34f)
                curveToRelative(0.29f, -0.29f, 0.76f, -0.29f, 1.06f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 0.9f, 10.23f)
                lineToRelative(-1.08f, -1.08f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -0.88f, -8.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(-2.13f, 2.12f)
                curveToRelative(0.3f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 0.86f, 5.93f)
                lineToRelative(-1.13f, -1.13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.79f, -3.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _LiveOff20!!
    }

@Suppress("ObjectPropertyName")
private var _LiveOff20: ImageVector? = null
