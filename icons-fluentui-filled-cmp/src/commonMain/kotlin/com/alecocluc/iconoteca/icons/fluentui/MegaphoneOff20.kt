package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneOff20: ImageVector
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
                moveTo(6f, 13.19f)
                lineToRelative(4.32f, 1.44f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6f, 13.75f)
                verticalLineToRelative(-0.56f)
                close()
                moveToRelative(12f, 1.92f)
                curveToRelative(0f, 0.23f, -0.05f, 0.44f, -0.14f, 0.63f)
                lineTo(7.71f, 5.6f)
                lineToRelative(8.4f, -2.24f)
                arcTo(1.5f, 1.5f, 0f, false, true, 18f, 4.8f)
                verticalLineToRelative(10.31f)
                close()
            }
        }.build()
        return _MegaphoneOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneOff20: ImageVector? = null
