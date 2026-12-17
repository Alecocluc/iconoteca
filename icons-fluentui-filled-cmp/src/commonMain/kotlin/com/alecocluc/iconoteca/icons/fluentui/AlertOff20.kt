package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertOff20: ImageVector
    get() {
        if (_AlertOff20 != null) {
            return _AlertOff20!!
        }
        _AlertOff20 = ImageVector.Builder(
            name = "AlertOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7.57f)
                curveToRelative(0.04f, -0.82f, 0.24f, -1.59f, 0.58f, -2.28f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.3f, 15f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.76f)
                verticalLineToRelative(-0.12f)
                lineToRelative(0.04f, -0.12f)
                lineTo(4f, 11.4f)
                verticalLineTo(7.57f)
                close()
                moveToRelative(13f, 6.68f)
                curveToRelative(0f, 0.18f, -0.06f, 0.34f, -0.16f, 0.46f)
                lineTo(5.79f, 3.66f)
                arcTo(6.1f, 6.1f, 0f, false, true, 9.99f, 2f)
                arcToRelative(5.92f, 5.92f, 0f, false, true, 6f, 5.36f)
                verticalLineToRelative(0.22f)
                lineToRelative(0.01f, 0.22f)
                verticalLineToRelative(3.6f)
                lineToRelative(0.95f, 2.6f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.01f, 0.09f)
                verticalLineToRelative(0.08f)
                close()
                moveTo(12.45f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineToRelative(4.9f)
                close()
            }
        }.build()
        return _AlertOff20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff20: ImageVector? = null
