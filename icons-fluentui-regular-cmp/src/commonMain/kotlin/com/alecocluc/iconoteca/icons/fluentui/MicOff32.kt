package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicOff32: ImageVector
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
                moveToRelative(10f, 11.41f)
                lineToRelative(-7.7f, -7.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineToRelative(-5.97f, -5.97f)
                arcTo(9.95f, 9.95f, 0f, false, true, 17f, 25.95f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.05f)
                arcTo(10f, 10f, 0f, false, true, 6f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 12.9f, 6.32f)
                lineToRelative(-1.42f, -1.43f)
                arcTo(6f, 6f, 0f, false, true, 10f, 16f)
                verticalLineToRelative(-4.58f)
                close()
                moveToRelative(8.03f, 8.04f)
                lineTo(12f, 13.4f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 6.03f, 3.45f)
                close()
                moveTo(20f, 16f)
                curveToRelative(0f, 0.15f, 0f, 0.3f, -0.02f, 0.44f)
                lineToRelative(1.65f, 1.65f)
                curveToRelative(0.24f, -0.65f, 0.37f, -1.35f, 0.37f, -2.09f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -11.84f, -1.38f)
                lineTo(12f, 8.47f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(3.14f, 3.6f)
                lineToRelative(1.48f, 1.48f)
                arcTo(9.95f, 9.95f, 0f, false, false, 26f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                curveToRelative(0f, 1.3f, -0.3f, 2.52f, -0.86f, 3.6f)
                close()
            }
        }.build()
        return _MicOff32!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff32: ImageVector? = null
