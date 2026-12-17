package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CallChevronDown16: ImageVector
    get() {
        if (_CallChevronDown16 != null) {
            return _CallChevronDown16!!
        }
        _CallChevronDown16 = ImageVector.Builder(
            name = "CallChevronDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.47f, 1.5f)
                curveToRelative(1f, -0.3f, 2.08f, 0.22f, 2.45f, 1.2f)
                lineToRelative(0.43f, 1.16f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 2.18f)
                lineToRelative(-1.07f, 0.98f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 0.59f, 1.42f)
                arcToRelative(6.28f, 6.28f, 0f, false, false, 0.93f, 1.23f)
                lineToRelative(1.4f, -0.44f)
                arcToRelative(2f, 2f, 0f, false, true, 2.14f, 0.64f)
                lineToRelative(0.79f, 0.96f)
                curveToRelative(0.66f, 0.8f, 0.59f, 2f, -0.18f, 2.7f)
                curveToRelative(-1.29f, 1.2f, -3.28f, 1.62f, -4.76f, 0.42f)
                arcToRelative(13.73f, 13.73f, 0f, false, true, -4.94f, -8.54f)
                curveTo(1.43f, 3.52f, 2.79f, 2f, 4.47f, 1.5f)
                close()
                moveToRelative(1.51f, 1.55f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -1.21f, -0.6f)
                curveTo(3.4f, 2.88f, 2.52f, 4f, 2.7f, 5.26f)
                arcToRelative(12.73f, 12.73f, 0f, false, false, 4.58f, 7.91f)
                curveToRelative(1f, 0.8f, 2.42f, 0.61f, 3.46f, -0.36f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, 0.09f, -1.34f)
                lineToRelative(-0.8f, -0.96f)
                arcToRelative(1f, 1f, 0f, false, false, -1.07f, -0.32f)
                lineToRelative(-1.67f, 0.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.1f)
                lineToRelative(-0.04f, -0.04f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -0.42f, -0.43f)
                arcTo(7.27f, 7.27f, 0f, false, true, 4.72f, 7f)
                lineToRelative(-0.01f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.47f)
                lineToRelative(1.3f, -1.19f)
                arcToRelative(1f, 1f, 0f, false, false, 0.25f, -1.09f)
                lineToRelative(-0.43f, -1.16f)
                close()
                moveToRelative(8.17f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(12f, 5.29f)
                lineToRelative(2.15f, -2.14f)
                close()
            }
        }.build()
        return _CallChevronDown16!!
    }

@Suppress("ObjectPropertyName")
private var _CallChevronDown16: ImageVector? = null
