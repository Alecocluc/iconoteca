package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Run32: ImageVector
    get() {
        if (_Run32 != null) {
            return _Run32!!
        }
        _Run32 = ImageVector.Builder(
            name = "Run32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 3.83f)
                curveToRelative(-0.1f, -0.54f, -0.62f, -0.9f, -1.17f, -0.81f)
                curveToRelative(-0.54f, 0.09f, -0.9f, 0.6f, -0.8f, 1.15f)
                lineToRelative(0.1f, 0.52f)
                curveTo(7.3f, 5.56f, 5.7f, 6.94f, 4.86f, 8.56f)
                arcToRelative(8.95f, 8.95f, 0f, false, false, -0.85f, 4.2f)
                lineToRelative(-1.48f, 1.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.58f, 3.6f)
                lineToRelative(13.84f, 9.36f)
                arcTo(8f, 8f, 0f, false, false, 21.42f, 29f)
                horizontalLineToRelative(4.09f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                curveToRelative(0f, -2.52f, -2.1f, -4.28f, -4.03f, -5.1f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, -1.6f, -1.21f)
                lineToRelative(-4.29f, -7.3f)
                lineToRelative(0.1f, -0.02f)
                curveToRelative(0.54f, -0.09f, 0.9f, -0.6f, 0.8f, -1.15f)
                curveToRelative(-0.1f, -0.54f, -0.62f, -0.9f, -1.17f, -0.81f)
                curveToRelative(-3.75f, 0.63f, -7.2f, -1.61f, -7.83f, -5.07f)
                close()
                moveTo(7.6f, 14.13f)
                lineTo(6f, 13.02f)
                curveToRelative(0f, -1.2f, 0.04f, -2.42f, 0.62f, -3.54f)
                curveToRelative(0.41f, -0.78f, 1.14f, -1.6f, 2.5f, -2.27f)
                lineToRelative(1.62f, 2.8f)
                arcToRelative(2f, 2f, 0f, false, true, -0.74f, 2.72f)
                lineToRelative(-2.39f, 1.38f)
                close()
                moveTo(14.85f, 19f)
                lineToRelative(-4.8f, -3.24f)
                lineToRelative(4.35f, -2.5f)
                arcToRelative(2f, 2f, 0f, false, true, 2.73f, 0.73f)
                lineToRelative(0.6f, 1.04f)
                arcToRelative(2f, 2f, 0f, false, true, -0.73f, 2.73f)
                lineToRelative(-2.15f, 1.24f)
                close()
                moveToRelative(6.53f, 6f)
                horizontalLineToRelative(6.57f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.44f, 1.98f)
                horizontalLineToRelative(-4.09f)
                arcToRelative(6f, 6f, 0f, false, true, -3.36f, -1.02f)
                lineTo(4.22f, 16.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, -0.72f)
                lineToRelative(0.88f, -1.12f)
                lineToRelative(14.17f, 9.56f)
                arcToRelative(4f, 4f, 0f, false, false, 2.23f, 0.68f)
                close()
            }
        }.build()
        return _Run32!!
    }

@Suppress("ObjectPropertyName")
private var _Run32: ImageVector? = null
