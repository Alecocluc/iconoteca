package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DialpadOff20: ImageVector
    get() {
        if (_DialpadOff20 != null) {
            return _DialpadOff20!!
        }
        _DialpadOff20 = ImageVector.Builder(
            name = "DialpadOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.9f, 3.9f)
                horizontalLineTo(6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.25f, 1.2f)
                lineToRelative(2.8f, 2.8f)
                horizontalLineTo(10f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.25f, 1.2f)
                lineToRelative(5.9f, 5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(15.25f, 12f)
                curveToRelative(0f, 0.31f, -0.12f, 0.6f, -0.3f, 0.82f)
                lineToRelative(-1.77f, -1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.07f, 0.94f)
                close()
                moveToRelative(-4f, -4f)
                curveToRelative(0f, 0.31f, -0.12f, 0.6f, -0.3f, 0.82f)
                lineTo(9.17f, 7.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.07f, 0.94f)
                close()
                moveToRelative(-4f, -4f)
                curveToRelative(0f, 0.31f, -0.12f, 0.6f, -0.3f, 0.82f)
                lineTo(5.17f, 3.06f)
                arcTo(1.25f, 1.25f, 0f, false, true, 7.25f, 4f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(10f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(11.25f, 16f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(14f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(15.25f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
            }
        }.build()
        return _DialpadOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DialpadOff20: ImageVector? = null
