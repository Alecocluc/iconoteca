package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbDislike20: ImageVector
    get() {
        if (_ThumbDislike20 != null) {
            return _ThumbDislike20!!
        }
        _ThumbDislike20 = ImageVector.Builder(
            name = "ThumbDislike20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.48f, 18.3f)
                curveToRelative(-0.8f, 0.83f, -2.09f, 0.38f, -2.43f, -0.6f)
                curveToRelative(-0.28f, -0.8f, -0.64f, -1.77f, -1f, -2.48f)
                curveTo(8f, 13.1f, 7.38f, 11.9f, 5.67f, 10.37f)
                curveToRelative(-0.23f, -0.2f, -0.52f, -0.36f, -0.84f, -0.49f)
                curveToRelative(-1.13f, -0.44f, -2.2f, -1.61f, -1.91f, -3f)
                lineToRelative(0.35f, -1.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.8f, -1.92f)
                lineToRelative(5.6f, -1.53f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.6f, 3.54f)
                lineToRelative(0.69f, 3.76f)
                arcTo(3f, 3f, 0f, false, true, 14f, 12.5f)
                horizontalLineToRelative(-0.89f)
                lineToRelative(0.01f, 0.05f)
                curveToRelative(0.08f, 0.41f, 0.18f, 0.97f, 0.24f, 1.58f)
                curveToRelative(0.07f, 0.62f, 0.1f, 1.29f, 0.05f, 1.92f)
                arcToRelative(3.68f, 3.68f, 0f, false, true, -0.5f, 1.73f)
                curveToRelative(-0.11f, 0.16f, -0.27f, 0.35f, -0.44f, 0.52f)
                close()
            }
        }.build()
        return _ThumbDislike20!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDislike20: ImageVector? = null
