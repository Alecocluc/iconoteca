package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MidiOff24: ImageVector
    get() {
        if (_MidiOff24 != null) {
            return _MidiOff24!!
        }
        _MidiOff24 = ImageVector.Builder(
            name = "MidiOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(18.94f, 20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.86f, 0.49f, -1.61f, 1.2f, -1.99f)
                lineToRelative(-0.98f, -0.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.31f, -0.07f, 0.61f, -0.18f, 0.89f)
                lineToRelative(-1.32f, -1.32f)
                verticalLineTo(12f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.82f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1.32f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(6.82f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(8.68f)
                lineTo(7.18f, 4f)
                horizontalLineToRelative(12.57f)
                close()
                moveTo(3.5f, 17.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.19f)
                lineToRelative(-2.94f, -2.94f)
                verticalLineToRelative(0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.19f)
                lineToRelative(-2f, -2f)
                verticalLineToRelative(4.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(5.75f)
                close()
                moveTo(4.25f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(5.94f)
                lineTo(7f, 8.06f)
                arcTo(1f, 1f, 0f, true, true, 5.94f, 7f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(-0.19f)
                close()
                moveToRelative(13f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _MidiOff24!!
    }

@Suppress("ObjectPropertyName")
private var _MidiOff24: ImageVector? = null
