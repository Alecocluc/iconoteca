package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Snooze16: ImageVector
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
                moveTo(4f, 7.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.57f, 0f, 0.92f, 0.61f, 0.66f, 1.1f)
                lineToRelative(-0.05f, 0.09f)
                lineTo(5.46f, 11f)
                horizontalLineTo(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.1f)
                lineToRelative(0.06f, -0.09f)
                lineTo(5.04f, 9f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(2.6f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5f, -5f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.56f, 0f, 0.9f, 0.58f, 0.68f, 1.06f)
                lineToRelative(-0.05f, 0.1f)
                lineTo(10.37f, 8f)
                horizontalLineToRelative(2.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, -1.06f)
                lineToRelative(0.05f, -0.1f)
                lineTo(11.13f, 4f)
                horizontalLineTo(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(3.6f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Snooze16!!
    }

@Suppress("ObjectPropertyName")
private var _Snooze16: ImageVector? = null
