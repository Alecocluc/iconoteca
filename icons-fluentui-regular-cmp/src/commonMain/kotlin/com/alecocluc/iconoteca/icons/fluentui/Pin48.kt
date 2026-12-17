package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pin48: ImageVector
    get() {
        if (_Pin48 != null) {
            return _Pin48!!
        }
        _Pin48 = ImageVector.Builder(
            name = "Pin48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42.45f, 16.18f)
                lineTo(31.82f, 5.55f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -7.61f, 1.23f)
                lineToRelative(-5.27f, 10.55f)
                curveToRelative(-0.15f, 0.3f, -0.4f, 0.52f, -0.71f, 0.62f)
                lineToRelative(-7.77f, 2.69f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.05f, 4.54f)
                lineTo(15.23f, 31f)
                lineTo(6f, 40.23f)
                verticalLineTo(42f)
                horizontalLineToRelative(1.77f)
                lineTo(17f, 32.77f)
                lineToRelative(5.82f, 5.82f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 4.54f, -1.05f)
                lineToRelative(2.69f, -7.77f)
                curveToRelative(0.1f, -0.3f, 0.33f, -0.56f, 0.62f, -0.7f)
                lineToRelative(10.55f, -5.28f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 1.23f, -7.6f)
                close()
                moveToRelative(-12.4f, -8.86f)
                lineToRelative(10.63f, 10.63f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.58f, 3.6f)
                lineToRelative(-10.55f, 5.28f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -1.86f, 2.13f)
                lineTo(25f, 36.73f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.41f, 0.1f)
                lineTo(11.18f, 23.4f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.1f, -0.41f)
                lineToRelative(7.76f, -2.69f)
                curveToRelative(0.93f, -0.32f, 1.7f, -0.99f, 2.13f, -1.86f)
                lineTo(26.45f, 7.9f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.6f, -0.58f)
                close()
            }
        }.build()
        return _Pin48!!
    }

@Suppress("ObjectPropertyName")
private var _Pin48: ImageVector? = null
