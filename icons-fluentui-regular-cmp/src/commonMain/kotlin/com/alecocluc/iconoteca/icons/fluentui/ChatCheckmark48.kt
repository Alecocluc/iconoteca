package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCheckmark48: ImageVector
    get() {
        if (_ChatCheckmark48 != null) {
            return _ChatCheckmark48!!
        }
        _ChatCheckmark48 = ImageVector.Builder(
            name = "ChatCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, -9.53f, 37.59f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcTo(20f, 20f, 0f, false, true, 24f, 4f)
                close()
                moveToRelative(0f, 2.5f)
                arcTo(17.5f, 17.5f, 0f, false, false, 8.84f, 32.75f)
                curveToRelative(0.17f, 0.29f, 0.21f, 0.64f, 0.12f, 0.96f)
                lineToRelative(-2.12f, 7.45f)
                lineToRelative(7.44f, -2.12f)
                curveToRelative(0.33f, -0.1f, 0.68f, -0.05f, 0.97f, 0.12f)
                arcTo(17.5f, 17.5f, 0f, true, false, 24f, 6.5f)
                close()
                moveToRelative(6.87f, 11.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.77f)
                lineToRelative(-11f, 11f)
                curveToRelative(-0.48f, 0.48f, -1.27f, 0.48f, -1.76f, 0f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.77f)
                lineToRelative(3.62f, 3.61f)
                lineToRelative(10.12f, -10.11f)
                close()
            }
        }.build()
        return _ChatCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark48: ImageVector? = null
