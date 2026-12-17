package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandRightOff16: ImageVector
    get() {
        if (_HandRightOff16 != null) {
            return _HandRightOff16!!
        }
        _HandRightOff16 = ImageVector.Builder(
            name = "HandRightOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.45f, 12.15f)
                lineToRelative(2.7f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.5f, 5.21f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 0.81f, 0.34f, 1.71f, 0.74f, 2.5f)
                curveToRelative(0.41f, 0.79f, 0.9f, 1.53f, 1.29f, 2.05f)
                curveToRelative(0.45f, 0.62f, 1.17f, 0.95f, 1.9f, 0.95f)
                horizontalLineToRelative(2.33f)
                curveToRelative(0.96f, 0f, 1.8f, -0.54f, 2.26f, -1.34f)
                curveToRelative(0.3f, -0.52f, 0.61f, -1.03f, 0.93f, -1.5f)
                close()
                moveTo(8.5f, 6.38f)
                lineTo(7f, 4.88f)
                verticalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.63f)
                close()
                moveToRelative(4.1f, 4.1f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.48f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.63f)
                curveToRelative(0.18f, -0.14f, 0.37f, -0.27f, 0.57f, -0.38f)
                curveToRelative(0.32f, -0.18f, 0.7f, -0.33f, 1.1f, -0.34f)
                curveToRelative(0.42f, 0f, 0.83f, 0.14f, 1.18f, 0.49f)
                curveToRelative(0.19f, 0.18f, 0.2f, 0.47f, 0.03f, 0.67f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(11.41f, 11.41f, 0f, false, false, -0.3f, 0.37f)
                arcToRelative(40.8f, 40.8f, 0f, false, false, -0.96f, 1.27f)
                close()
                moveTo(4.57f, 2.44f)
                lineTo(6f, 3.88f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.43f, -0.3f)
                close()
            }
        }.build()
        return _HandRightOff16!!
    }

@Suppress("ObjectPropertyName")
private var _HandRightOff16: ImageVector? = null
