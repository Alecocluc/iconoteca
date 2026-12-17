package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiplePerson32: ImageVector
    get() {
        if (_ChatMultiplePerson32 != null) {
            return _ChatMultiplePerson32!!
        }
        _ChatMultiplePerson32 = ImageVector.Builder(
            name = "ChatMultiplePerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.55f, 8.81f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 5.35f, 14.38f)
                lineToRelative(1.05f, 3.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.84f, 1.83f)
                lineTo(24.2f, 27.9f)
                arcToRelative(10.46f, 10.46f, 0f, false, true, -12.55f, -2.42f)
                arcToRelative(12.15f, 12.15f, 0f, false, false, 2.8f, -0.13f)
                arcToRelative(8.46f, 8.46f, 0f, false, false, 9.14f, 0.61f)
                arcToRelative(1f, 1f, 0f, false, true, 0.75f, -0.09f)
                lineToRelative(3.45f, 0.93f)
                lineToRelative(-0.93f, -3.46f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, -0.74f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -2.62f, -11.08f)
                curveToRelative(-0.16f, -0.94f, -0.43f, -1.85f, -0.8f, -2.7f)
                close()
                moveTo(12.5f, 3f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, -4.7f, 19.9f)
                lineTo(3.9f, 23.93f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.84f, -1.83f)
                lineToRelative(1.05f, -3.92f)
                arcTo(10.47f, 10.47f, 0f, false, true, 2f, 13.5f)
                curveTo(2f, 7.7f, 6.7f, 3f, 12.5f, 3f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -7.45f, 12.59f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 0.74f)
                lineToRelative(-0.93f, 3.46f)
                lineToRelative(3.45f, -0.93f)
                arcToRelative(1f, 1f, 0f, false, true, 0.75f, 0.1f)
                arcTo(8.5f, 8.5f, 0f, true, false, 12.5f, 5f)
                close()
                moveToRelative(3f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 2f, -1.5f, 4f, -5f, 4f)
                reflectiveCurveToRelative(-5f, -2f, -5f, -4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-3f, -7f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
        }.build()
        return _ChatMultiplePerson32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiplePerson32: ImageVector? = null
