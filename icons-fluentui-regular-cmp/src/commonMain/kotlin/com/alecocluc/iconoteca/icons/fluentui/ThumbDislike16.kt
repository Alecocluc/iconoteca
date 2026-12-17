package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ThumbDislike16: ImageVector
    get() {
        if (_ThumbDislike16 != null) {
            return _ThumbDislike16!!
        }
        _ThumbDislike16 = ImageVector.Builder(
            name = "ThumbDislike16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.58f, 10f)
                lineToRelative(0.05f, 0.45f)
                arcToRelative(11f, 11f, 0f, false, true, -0.02f, 2.68f)
                curveToRelative(-0.07f, 0.44f, -0.2f, 0.88f, -0.44f, 1.23f)
                curveToRelative(-0.25f, 0.38f, -0.64f, 0.64f, -1.17f, 0.64f)
                curveToRelative(-0.52f, 0f, -0.83f, -0.37f, -1.02f, -0.7f)
                curveToRelative(-0.2f, -0.31f, -0.36f, -0.75f, -0.54f, -1.2f)
                lineToRelative(-0.01f, -0.03f)
                curveToRelative(-0.55f, -1.4f, -1.3f, -3.31f, -3.3f, -4.65f)
                curveToRelative(-0.31f, -0.2f, -0.6f, -0.36f, -0.86f, -0.46f)
                curveToRelative(-0.7f, -0.3f, -1.32f, -1.06f, -1.16f, -1.94f)
                lineToRelative(0.23f, -1.2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.43f, -1.55f)
                lineToRelative(4.95f, -1.38f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.37f, 2.73f)
                lineToRelative(0.46f, 2.42f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.09f, 10f)
                horizontalLineToRelative(-0.51f)
                close()
                moveToRelative(1.53f, -5.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.13f, -1.94f)
                lineTo(4.03f, 4.23f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, 0.78f)
                lineToRelative(-0.22f, 1.2f)
                curveToRelative(-0.06f, 0.28f, 0.16f, 0.66f, 0.55f, 0.82f)
                curveToRelative(0.31f, 0.13f, 0.66f, 0.31f, 1.03f, 0.55f)
                curveToRelative(2.28f, 1.53f, 3.13f, 3.7f, 3.67f, 5.11f)
                lineToRelative(0.01f, 0.02f)
                curveToRelative(0.2f, 0.5f, 0.33f, 0.85f, 0.47f, 1.08f)
                arcTo(0.73f, 0.73f, 0f, false, false, 9f, 14f)
                curveToRelative(0.14f, 0f, 0.25f, -0.05f, 0.35f, -0.2f)
                curveToRelative(0.12f, -0.18f, 0.22f, -0.46f, 0.28f, -0.83f)
                arcToRelative(10.06f, 10.06f, 0f, false, false, -0.08f, -3.12f)
                lineToRelative(-0.03f, -0.2f)
                lineToRelative(-0.01f, -0.05f)
                verticalLineTo(9.6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 9f)
                horizontalLineToRelative(1.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.47f, -1.78f)
                lineToRelative(-0.45f, -2.42f)
                close()
            }
        }.build()
        return _ThumbDislike16!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDislike16: ImageVector? = null
