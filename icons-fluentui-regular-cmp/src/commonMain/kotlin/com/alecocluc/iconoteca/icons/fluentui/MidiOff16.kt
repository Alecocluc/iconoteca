package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MidiOff16: ImageVector
    get() {
        if (_MidiOff16 != null) {
            return _MidiOff16!!
        }
        _MidiOff16 = ImageVector.Builder(
            name = "MidiOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(12.29f, 13f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.83f, 0.57f, -1.52f, 1.34f, -1.7f)
                lineToRelative(-1.2f, -1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(13.25f, 3f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.45f, -0.17f, 0.86f, -0.46f, 1.17f)
                lineToRelative(-0.7f, -0.7f)
                curveToRelative(0.1f, -0.13f, 0.16f, -0.3f, 0.16f, -0.47f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.1f, -0.03f, 0.2f, -0.1f, 0.29f)
                lineToRelative(-0.9f, -0.91f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(14f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(8.13f)
                close()
                moveTo(2f, 11.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.54f)
                lineToRelative(-1.32f, -1.33f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 10.5f)
                verticalLineToRelative(-0.8f)
                lineTo(7.3f, 8f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.25f)
                close()
                moveTo(2.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(4.3f)
                lineToRelative(-3f, -3f)
                horizontalLineToRelative(-0.55f)
                close()
                moveToRelative(0.75f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _MidiOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MidiOff16: ImageVector? = null
