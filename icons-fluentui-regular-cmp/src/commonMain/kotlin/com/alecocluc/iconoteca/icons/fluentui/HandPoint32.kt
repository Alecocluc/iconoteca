package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandPoint32: ImageVector
    get() {
        if (_HandPoint32 != null) {
            return _HandPoint32!!
        }
        _HandPoint32 = ImageVector.Builder(
            name = "HandPoint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 4f)
                curveToRelative(-0.82f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1.39f, 0.92f)
                lineToRelative(-2.76f, -1.17f)
                arcToRelative(4.92f, 4.92f, 0f, false, false, -5.55f, 1.22f)
                curveToRelative(7.67f, 3.38f, 10.72f, 6.61f, 12.11f, 9.4f)
                curveToRelative(0.56f, 1.13f, 1.59f, 1.75f, 2.56f, 1.6f)
                lineToRelative(4.73f, -0.71f)
                arcToRelative(2f, 2f, 0f, false, false, 1.64f, -1.49f)
                lineToRelative(1.5f, -5.96f)
                arcToRelative(5f, 5f, 0f, false, false, -4.08f, -6.17f)
                lineToRelative(-4.9f, -0.75f)
                arcToRelative(1f, 1f, 0f, false, true, -0.86f, -0.99f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(12f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                verticalLineToRelative(5.54f)
                lineToRelative(4.06f, 0.63f)
                arcToRelative(7f, 7f, 0f, false, true, 5.73f, 8.63f)
                lineToRelative(-1.51f, 5.96f)
                arcTo(4f, 4f, 0f, false, true, 24f, 29.24f)
                lineToRelative(-4.73f, 0.71f)
                curveToRelative(-2.09f, 0.32f, -3.83f, -1.05f, -4.65f, -2.69f)
                curveToRelative(-1.13f, -2.27f, -3.83f, -5.33f, -11.7f, -8.72f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -2.23f)
                arcToRelative(6.92f, 6.92f, 0f, false, true, 8.36f, -2.4f)
                lineToRelative(1.37f, 0.58f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _HandPoint32!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint32: ImageVector? = null
