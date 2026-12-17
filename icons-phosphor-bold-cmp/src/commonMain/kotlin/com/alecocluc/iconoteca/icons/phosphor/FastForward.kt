package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.81f, 111.29f)
                lineTo(154.63f, 55.12f)
                arcTo(19.91f, 19.91f, 0f, false, false, 124f, 71.84f)
                verticalLineToRelative(30f)
                lineTo(50.63f, 55.12f)
                arcTo(19.91f, 19.91f, 0f, false, false, 20f, 71.84f)
                verticalLineTo(184.16f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, 30.63f, 16.72f)
                lineTo(124f, 154.15f)
                verticalLineToRelative(30f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, 30.63f, 16.72f)
                lineToRelative(88.18f, -56.17f)
                arcToRelative(19.79f, 19.79f, 0f, false, false, 0f, -33.42f)
                close()
                moveTo(44f, 176.64f)
                verticalLineTo(79.36f)
                lineTo(120.38f, 128f)
                close()
                moveToRelative(104f, 0f)
                verticalLineTo(79.36f)
                lineTo(224.38f, 128f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
