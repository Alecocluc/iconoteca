package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiplePerson20: ImageVector
    get() {
        if (_ChatMultiplePerson20 != null) {
            return _ChatMultiplePerson20!!
        }
        _ChatMultiplePerson20 = ImageVector.Builder(
            name = "ChatMultiplePerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.8f, 6.63f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 1.38f, 8.04f)
                lineToRelative(0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.21f, 1.32f)
                lineToRelative(-2.49f, -0.7f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -7.7f, -1.63f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 1.75f, 0.26f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 5.67f, 0.4f)
                lineToRelative(0.18f, -0.09f)
                lineToRelative(2.86f, 0.8f)
                lineToRelative(-0.97f, -2.53f)
                lineToRelative(0.13f, -0.21f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -0.16f, -5.98f)
                curveToRelative(-0.01f, -0.6f, -0.1f, -1.2f, -0.24f, -1.76f)
                close()
                moveTo(8.54f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -2.78f, 12.38f)
                lineToRelative(-2.49f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, -1.33f)
                lineToRelative(0.8f, -2.08f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8.53f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.7f, 8.37f)
                lineToRelative(0.13f, 0.2f)
                lineTo(3f, 14.12f)
                lineToRelative(2.86f, -0.8f)
                lineToRelative(0.18f, 0.09f)
                arcTo(5.5f, 5.5f, 0f, true, false, 8.54f, 3f)
                close()
                moveToRelative(1.71f, 6f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                curveToRelative(0f, 1.25f, -1f, 2.25f, -3f, 2.25f)
                reflectiveCurveToRelative(-3f, -1f, -3f, -2.25f)
                curveTo(5.5f, 9.56f, 6.06f, 9f, 6.75f, 9f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(8.5f, 4.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
            }
        }.build()
        return _ChatMultiplePerson20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiplePerson20: ImageVector? = null
