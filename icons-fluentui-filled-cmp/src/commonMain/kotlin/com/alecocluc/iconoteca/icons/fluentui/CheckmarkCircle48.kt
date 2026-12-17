package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkCircle48: ImageVector
    get() {
        if (_CheckmarkCircle48 != null) {
            return _CheckmarkCircle48!!
        }
        _CheckmarkCircle48 = ImageVector.Builder(
            name = "CheckmarkCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(8.63f, 13.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.66f, -0.1f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-10.12f, 10.11f)
                lineToRelative(-3.62f, -3.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.85f, 1.66f)
                lineToRelative(0.09f, 0.1f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.45f, 0.46f, 1.17f, 0.49f, 1.66f, 0.1f)
                lineToRelative(0.1f, -0.1f)
                lineToRelative(11f, -11f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                close()
            }
        }.build()
        return _CheckmarkCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle48: ImageVector? = null
