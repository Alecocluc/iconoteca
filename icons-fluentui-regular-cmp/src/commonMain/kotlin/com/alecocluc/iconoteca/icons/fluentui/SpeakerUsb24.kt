package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerUsb24: ImageVector
    get() {
        if (_SpeakerUsb24 != null) {
            return _SpeakerUsb24!!
        }
        _SpeakerUsb24 = ImageVector.Builder(
            name = "SpeakerUsb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.06f, -0.96f)
                lineTo(7.98f, 7.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 7.5f, 2f, 8.52f, 2f, 9.76f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.73f)
                lineToRelative(4.96f, 4.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.06f, -0.95f)
                verticalLineTo(4.25f)
                close()
                moveTo(8.52f, 9f)
                lineToRelative(4.98f, -4.21f)
                verticalLineTo(19.2f)
                lineTo(8.52f, 15f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.27f)
                close()
                moveToRelative(7.64f, 4.95f)
                lineTo(17.5f, 16f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                lineToRelative(1.33f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0.17f, -0.56f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3.4f)
                curveToRelative(0f, 0.2f, 0.06f, 0.4f, 0.16f, 0.55f)
                close()
                moveTo(18.5f, 7.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7.5f)
                close()
            }
        }.build()
        return _SpeakerUsb24!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerUsb24: ImageVector? = null
