package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MidiOff20: ImageVector
    get() {
        if (_MidiOff20 != null) {
            return _MidiOff20!!
        }
        _MidiOff20 = ImageVector.Builder(
            name = "MidiOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15.29f, 16f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 1.39f, -1.9f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(16f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.52f, -0.2f, 1f, -0.53f, 1.35f)
                lineToRelative(-0.7f, -0.7f)
                arcTo(1f, 1f, 0f, false, false, 17f, 14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.88f)
                lineToRelative(-1f, -1f)
                verticalLineTo(10f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(7.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(16f)
                close()
                moveTo(3f, 14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(10.3f)
                lineTo(12f, 12.7f)
                verticalLineToRelative(0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-1.8f)
                lineTo(9.3f, 10f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(1f, -9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5.3f)
                lineToRelative(-4f, -4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1.25f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(14.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _MidiOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MidiOff20: ImageVector? = null
