package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Snooze16: ImageVector
    get() {
        if (_Snooze16 != null) {
            return _Snooze16!!
        }
        _Snooze16 = ImageVector.Builder(
            name = "Snooze16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 8f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.4f, 0f, 0.62f, 0.43f, 0.43f, 0.75f)
                lineToRelative(-0.04f, 0.07f)
                lineTo(5.07f, 11f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineToRelative(0.05f, -0.07f)
                lineTo(5.43f, 9f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(2.6f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5f, -5f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.38f, 0f, 0.6f, 0.4f, 0.45f, 0.71f)
                lineToRelative(-0.04f, 0.08f)
                lineTo(9.96f, 8f)
                horizontalLineToRelative(2.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 1f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(0.04f, -0.08f)
                lineTo(11.54f, 4f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(3.6f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Snooze16!!
    }

@Suppress("ObjectPropertyName")
private var _Snooze16: ImageVector? = null
