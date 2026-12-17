package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicOff32: ImageVector
    get() {
        if (_MicOff32 != null) {
            return _MicOff32!!
        }
        _MicOff32 = ImageVector.Builder(
            name = "MicOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11.41f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 9.48f, 4.9f)
                lineToRelative(1.43f, 1.42f)
                arcTo(8f, 8f, 0f, false, true, 8f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, -2.01f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 9f, 9.95f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3.05f)
                curveToRelative(2.01f, -0.2f, 3.85f, -1f, 5.33f, -2.2f)
                lineToRelative(5.96f, 5.96f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineTo(10f, 11.4f)
                close()
                moveToRelative(13.14f, 8.2f)
                lineToRelative(1.48f, 1.47f)
                arcTo(9.95f, 9.95f, 0f, false, false, 26f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                curveToRelative(0f, 1.3f, -0.3f, 2.52f, -0.86f, 3.6f)
                close()
                moveTo(10.16f, 6.62f)
                lineTo(21.63f, 18.1f)
                curveToRelative(0.24f, -0.65f, 0.37f, -1.35f, 0.37f, -2.09f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -11.84f, -1.38f)
                close()
            }
        }.build()
        return _MicOff32!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff32: ImageVector? = null
