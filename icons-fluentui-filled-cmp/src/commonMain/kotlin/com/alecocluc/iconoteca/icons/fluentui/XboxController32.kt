package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.XboxController32: ImageVector
    get() {
        if (_XboxController32 != null) {
            return _XboxController32!!
        }
        _XboxController32 = ImageVector.Builder(
            name = "XboxController32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.93f, 6.36f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -2.3f, -0.29f)
                lineToRelative(-1.65f, 0.32f)
                arcToRelative(4f, 4f, 0f, false, false, -2.8f, 2.1f)
                curveToRelative(-1.92f, 3.76f, -3.37f, 6.83f, -3.93f, 9.45f)
                curveToRelative(-0.57f, 2.7f, -0.22f, 5.02f, 1.51f, 7.13f)
                curveToRelative(1.15f, 1.4f, 3.13f, 1.11f, 4.15f, -0.05f)
                curveToRelative(0.8f, -0.9f, 1.7f, -1.94f, 2.58f, -2.97f)
                arcTo(3.01f, 3.01f, 0f, false, true, 12.77f, 21f)
                horizontalLineToRelative(6.45f)
                curveToRelative(0.88f, 0f, 1.71f, 0.38f, 2.29f, 1.05f)
                arcToRelative(336.1f, 336.1f, 0f, false, false, 2.57f, 2.97f)
                curveToRelative(1.03f, 1.16f, 3f, 1.44f, 4.15f, 0.05f)
                curveToRelative(1.74f, -2.11f, 2.09f, -4.43f, 1.51f, -7.13f)
                curveToRelative(-0.56f, -2.62f, -2f, -5.7f, -3.92f, -9.45f)
                arcToRelative(4f, 4f, 0f, false, false, -2.8f, -2.1f)
                lineToRelative(-1.66f, -0.32f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -2.3f, 0.3f)
                lineToRelative(-0.44f, 0.22f)
                curveToRelative(-0.5f, 0.27f, -1.03f, 0.41f, -1.55f, 0.41f)
                horizontalLineToRelative(-2.15f)
                curveToRelative(-0.52f, 0f, -1.05f, -0.14f, -1.55f, -0.4f)
                lineToRelative(-0.44f, -0.24f)
                close()
                moveTo(16f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _XboxController32!!
    }

@Suppress("ObjectPropertyName")
private var _XboxController32: ImageVector? = null
