package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerEdit24: ImageVector
    get() {
        if (_SpeakerEdit24 != null) {
            return _SpeakerEdit24!!
        }
        _SpeakerEdit24 = ImageVector.Builder(
            name = "SpeakerEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.25f)
                verticalLineToRelative(11.1f)
                lineToRelative(-2.51f, 2.51f)
                curveToRelative(-0.45f, 0.45f, -0.77f, 1f, -0.94f, 1.6f)
                lineTo(8.43f, 16.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.5f, -0.2f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.24f)
                verticalLineToRelative(-4.5f)
                curveTo(2f, 8.51f, 3f, 7.5f, 4.25f, 7.5f)
                horizontalLineToRelative(3.68f)
                curveToRelative(0.18f, 0f, 0.36f, -0.07f, 0.5f, -0.19f)
                lineToRelative(4.49f, -4f)
                curveToRelative(0.8f, -0.7f, 2.08f, -0.14f, 2.08f, 0.94f)
                close()
                moveToRelative(3.4f, 7.71f)
                curveToRelative(0.17f, -0.18f, 0.37f, -0.34f, 0.58f, -0.47f)
                arcToRelative(6.96f, 6.96f, 0f, false, false, -0.82f, -2.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.32f, 0.72f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, 0.58f, 3.54f)
                lineToRelative(0.97f, -0.97f)
                close()
                moveToRelative(2.04f, -0.95f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 1.53f, 0.24f)
                arcToRelative(9.95f, 9.95f, 0f, false, false, -1.93f, -5.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.2f, 0.9f)
                arcToRelative(8.45f, 8.45f, 0f, false, true, 1.6f, 4.06f)
                close()
                moveToRelative(-1.34f, 1.66f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.71f, 1.25f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.52f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.28f, 2.28f, 0f, true, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _SpeakerEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerEdit24: ImageVector? = null
