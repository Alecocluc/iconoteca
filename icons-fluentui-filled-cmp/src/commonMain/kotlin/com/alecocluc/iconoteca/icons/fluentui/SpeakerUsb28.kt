package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerUsb28: ImageVector
    get() {
        if (_SpeakerUsb28 != null) {
            return _SpeakerUsb28!!
        }
        _SpeakerUsb28 = ImageVector.Builder(
            name = "SpeakerUsb28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 4.81f)
                curveToRelative(0f, -1.09f, -1.3f, -1.66f, -2.1f, -0.9f)
                lineTo(9.45f, 8.52f)
                curveToRelative(-0.33f, 0.3f, -0.75f, 0.48f, -1.2f, 0.48f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 12.26f)
                verticalLineToRelative(3.49f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.45f, 0f, 0.87f, 0.17f, 1.2f, 0.47f)
                lineToRelative(4.94f, 4.63f)
                curveToRelative(0.8f, 0.74f, 2.1f, 0.18f, 2.1f, -0.92f)
                verticalLineTo(4.81f)
                close()
                moveToRelative(3f, 16.19f)
                verticalLineToRelative(-2.33f)
                lineToRelative(-1.37f, -2.44f)
                arcToRelative(1f, 1f, 0f, false, true, -0.13f, -0.5f)
                verticalLineToRelative(-4.16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.57f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.17f)
                arcToRelative(1f, 1f, 0f, false, true, -0.13f, 0.49f)
                lineToRelative(-1.37f, 2.44f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(4f, -12.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.07f)
                horizontalLineToRelative(3f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _SpeakerUsb28!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerUsb28: ImageVector? = null
