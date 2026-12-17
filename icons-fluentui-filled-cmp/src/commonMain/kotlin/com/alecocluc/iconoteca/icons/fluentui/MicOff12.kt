package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicOff12: ImageVector
    get() {
        if (_MicOff12 != null) {
            return _MicOff12!!
        }
        _MicOff12 = ImageVector.Builder(
            name = "MicOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.85f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4f, 4.71f)
                verticalLineToRelative(0.79f)
                arcToRelative(2f, 2f, 0f, false, false, 2.68f, 1.88f)
                lineToRelative(0.75f, 0.76f)
                arcTo(3f, 3f, 0f, false, true, 3f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 3.5f, 3.97f)
                verticalLineToRelative(1.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(9.47f)
                curveToRelative(0.6f, -0.08f, 1.17f, -0.29f, 1.66f, -0.6f)
                lineToRelative(1.99f, 1.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                close()
                moveTo(9.52f, 7.4f)
                lineToRelative(-0.75f, -0.75f)
                arcTo(3f, 3f, 0f, false, false, 9f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                curveToRelative(0f, 0.69f, -0.17f, 1.33f, -0.48f, 1.9f)
                close()
                moveTo(7.97f, 5.85f)
                lineTo(4.22f, 2.09f)
                arcTo(2f, 2f, 0f, false, true, 8f, 3f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.12f, -0.01f, 0.24f, -0.03f, 0.35f)
                close()
            }
        }.build()
        return _MicOff12!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff12: ImageVector? = null
