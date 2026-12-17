package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicOff48: ImageVector
    get() {
        if (_MicOff48 != null) {
            return _MicOff48!!
        }
        _MicOff48 = ImageVector.Builder(
            name = "MicOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 17.77f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 12.7f, 6.47f)
                lineToRelative(2.36f, 2.36f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, -18.56f, -9.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 12.5f, 13.92f)
                verticalLineToRelative(5.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-5.04f)
                curveToRelative(2.96f, -0.2f, 5.67f, -1.34f, 7.84f, -3.1f)
                lineToRelative(8.78f, 8.77f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, -1.76f)
                lineToRelative(-37f, -37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(16f, 17.77f)
                close()
                moveToRelative(18.26f, 11.18f)
                lineToRelative(1.84f, 1.85f)
                curveToRelative(1.2f, -2.07f, 1.9f, -4.48f, 1.9f, -7.05f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                curveToRelative(0f, 1.87f, -0.45f, 3.64f, -1.24f, 5.2f)
                close()
                moveTo(16.09f, 10.8f)
                lineToRelative(15.56f, 15.56f)
                arcTo(8f, 8f, 0f, false, false, 32f, 24f)
                verticalLineTo(12f)
                arcToRelative(8f, 8f, 0f, false, false, -15.9f, -1.21f)
                close()
            }
        }.build()
        return _MicOff48!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff48: ImageVector? = null
