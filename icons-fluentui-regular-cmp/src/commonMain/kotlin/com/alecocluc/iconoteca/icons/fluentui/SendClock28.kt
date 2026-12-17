package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendClock28: ImageVector
    get() {
        if (_SendClock28 != null) {
            return _SendClock28!!
        }
        _SendClock28 = ImageVector.Builder(
            name = "SendClock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveTo(2.04f, 4.08f)
                arcTo(1.25f, 1.25f, 0f, false, true, 3.8f, 2.62f)
                lineToRelative(21.5f, 10.25f)
                curveToRelative(0.85f, 0.4f, 0.93f, 1.53f, 0.26f, 2.09f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.67f, -1.57f)
                lineTo(3.63f, 4.2f)
                lineToRelative(2.42f, 9.04f)
                horizontalLineToRelative(11.2f)
                curveToRelative(0.22f, 0f, 0.42f, 0.1f, 0.55f, 0.25f)
                curveToRelative(-0.77f, 0.3f, -1.49f, 0.73f, -2.12f, 1.25f)
                horizontalLineTo(6.05f)
                lineTo(3.63f, 23.8f)
                lineToRelative(9.47f, -4.51f)
                arcToRelative(7.56f, 7.56f, 0f, false, false, -0.08f, 1.7f)
                lineToRelative(-9.23f, 4.4f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.75f, -1.45f)
                lineTo(4.7f, 14f)
                lineTo(2.04f, 4.08f)
                close()
                moveTo(20.5f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _SendClock28!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock28: ImageVector? = null
