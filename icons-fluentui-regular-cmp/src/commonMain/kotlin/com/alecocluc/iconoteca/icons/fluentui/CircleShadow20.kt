package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleShadow20: ImageVector
    get() {
        if (_CircleShadow20 != null) {
            return _CircleShadow20!!
        }
        _CircleShadow20 = ImageVector.Builder(
            name = "CircleShadow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.29f, 17f)
                arcToRelative(7.1f, 7.1f, 0f, false, true, -1.73f, -0.15f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, 0.7f)
                lineToRelative(0.47f, 0.47f)
                arcToRelative(7f, 7f, 0f, true, true, 9.72f, -9.7f)
                lineToRelative(-0.48f, -0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.2f, 2.21f)
                arcTo(7.03f, 7.03f, 0f, false, true, 17f, 10.3f)
                lineToRelative(-1.89f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.71f)
                lineToRelative(2.43f, 2.44f)
                curveToRelative(-0.1f, 0.41f, -0.22f, 0.82f, -0.39f, 1.2f)
                lineTo(14.1f, 10.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.56f, 2.57f)
                curveToRelative(-0.2f, 0.32f, -0.42f, 0.63f, -0.67f, 0.91f)
                lineToRelative(-2.44f, -2.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.43f, 2.44f)
                curveToRelative(-0.28f, 0.25f, -0.59f, 0.47f, -0.91f, 0.67f)
                lineTo(11.1f, 13.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.34f, 2.35f)
                curveToRelative(-0.39f, 0.16f, -0.79f, 0.29f, -1.2f, 0.38f)
                lineTo(9.1f, 14.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.89f, 1.9f)
                close()
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
        }.build()
        return _CircleShadow20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleShadow20: ImageVector? = null
