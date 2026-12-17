package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartBroken16: ImageVector
    get() {
        if (_HeartBroken16 != null) {
            return _HeartBroken16!!
        }
        _HeartBroken16 = ImageVector.Builder(
            name = "HeartBroken16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.95f, 3.94f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(0.44f, 0.46f)
                lineToRelative(0.45f, -0.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.62f, 4.6f)
                lineToRelative(-4.69f, 4.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-4.71f, -4.7f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.01f, -4.6f)
                close()
                moveToRelative(5.07f, 8.24f)
                lineToRelative(4.33f, -4.33f)
                curveToRelative(0.87f, -0.88f, 0.87f, -2.3f, -0.01f, -3.18f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.2f, -0.01f)
                lineToRelative(-0.24f, 0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.05f)
                lineTo(7.71f, 6.11f)
                lineToRelative(1.64f, 1.65f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(8.29f, 8.1f)
                lineTo(6.65f, 6.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                lineToRelative(-0.46f, -0.46f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                curveToRelative(-0.87f, 0.87f, -0.87f, 2.3f, 0.01f, 3.17f)
                lineToRelative(4.36f, 4.36f)
                close()
            }
        }.build()
        return _HeartBroken16!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken16: ImageVector? = null
