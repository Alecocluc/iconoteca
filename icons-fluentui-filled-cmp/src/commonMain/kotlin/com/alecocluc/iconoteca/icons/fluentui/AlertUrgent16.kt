package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertUrgent16: ImageVector
    get() {
        if (_AlertUrgent16 != null) {
            return _AlertUrgent16!!
        }
        _AlertUrgent16 = ImageVector.Builder(
            name = "AlertUrgent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.04f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.26f)
                arcTo(7.8f, 7.8f, 0f, false, true, 15f, 8.48f)
                verticalLineToRelative(0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.01f)
                verticalLineToRelative(-0.05f)
                curveToRelative(0.02f, -0.34f, 0.1f, -2.16f, -0.93f, -3.86f)
                arcToRelative(7.21f, 7.21f, 0f, false, false, -2.77f, -2.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, -0.66f)
                close()
                moveToRelative(0.05f, 2.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.11f)
                reflectiveCurveToRelative(0.24f, 0.15f, 0.52f, 0.4f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, 1.46f, 3.19f)
                verticalLineToRelative(0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -1.56f, -2.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, -0.7f)
                close()
                moveToRelative(-7.55f, 7f)
                arcToRelative(4f, 4f, 0f, false, true, 6.92f, -4f)
                lineToRelative(0.82f, 1.42f)
                lineTo(12.2f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.84f)
                lineToRelative(-2.53f, 1.46f)
                lineToRelative(-2.74f, 1.58f)
                lineToRelative(-2.53f, 1.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, -0.38f)
                lineToRelative(-0.24f, -2.34f)
                lineToRelative(-0.82f, -1.42f)
                close()
                moveToRelative(7.71f, 1.9f)
                lineToRelative(-3f, 1.73f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3f, -1.73f)
                close()
            }
        }.build()
        return _AlertUrgent16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent16: ImageVector? = null
