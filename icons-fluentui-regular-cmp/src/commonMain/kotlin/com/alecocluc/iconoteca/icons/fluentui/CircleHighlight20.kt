package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleHighlight20: ImageVector
    get() {
        if (_CircleHighlight20 != null) {
            return _CircleHighlight20!!
        }
        _CircleHighlight20 = ImageVector.Builder(
            name = "CircleHighlight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.71f, 3f)
                arcToRelative(7.1f, 7.1f, 0f, false, true, 1.73f, 0.15f)
                lineToRelative(2.2f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, -0.7f)
                lineToRelative(-0.47f, -0.47f)
                arcToRelative(7f, 7f, 0f, true, true, -9.72f, 9.7f)
                lineToRelative(0.48f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-2.2f, -2.21f)
                arcTo(7.03f, 7.03f, 0f, false, true, 3f, 9.7f)
                lineToRelative(1.89f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.71f)
                lineTo(3.18f, 8.46f)
                curveToRelative(0.1f, -0.41f, 0.22f, -0.82f, 0.39f, -1.2f)
                lineTo(5.9f, 9.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(4.05f, 6.33f)
                curveToRelative(0.2f, -0.32f, 0.42f, -0.63f, 0.67f, -0.91f)
                lineToRelative(2.44f, 2.43f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(5.43f, 4.7f)
                curveToRelative(0.28f, -0.25f, 0.59f, -0.47f, 0.91f, -0.67f)
                lineTo(8.9f, 6.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.27f, 3.55f)
                curveToRelative(0.39f, -0.16f, 0.79f, -0.29f, 1.2f, -0.38f)
                lineTo(10.9f, 5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(9.72f, 3f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _CircleHighlight20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHighlight20: ImageVector? = null
