package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerMute28: ImageVector
    get() {
        if (_SpeakerMute28 != null) {
            return _SpeakerMute28!!
        }
        _SpeakerMute28 = ImageVector.Builder(
            name = "SpeakerMute28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.4f, 3.9f)
                curveToRelative(0.8f, -0.75f, 2.1f, -0.18f, 2.1f, 0.91f)
                verticalLineToRelative(18.37f)
                curveToRelative(0f, 1.1f, -1.3f, 1.66f, -2.1f, 0.92f)
                lineToRelative(-4.94f, -4.63f)
                curveToRelative(-0.33f, -0.3f, -0.75f, -0.47f, -1.2f, -0.47f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -1.79f, 1.46f, -3.24f, 3.25f, -3.24f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.45f, 0f, 0.87f, -0.17f, 1.2f, -0.48f)
                lineToRelative(4.93f, -4.63f)
                close()
                moveToRelative(0.6f, 1.5f)
                lineToRelative(-4.52f, 4.23f)
                curveToRelative(-0.6f, 0.56f, -1.4f, 0.88f, -2.22f, 0.88f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.49f)
                curveToRelative(0f, 0.96f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.83f, 0f, 1.62f, 0.31f, 2.22f, 0.88f)
                lineTo(15f, 22.6f)
                verticalLineTo(5.39f)
                close()
                moveToRelative(4.78f, 5.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(20.94f, 14f)
                lineToRelative(-2.22f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.07f)
                lineToRelative(2.22f, -2.2f)
                lineToRelative(2.22f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.22f, -2.2f)
                lineToRelative(2.22f, -2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(22f, 12.95f)
                lineToRelative(-2.22f, -2.23f)
                close()
            }
        }.build()
        return _SpeakerMute28!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerMute28: ImageVector? = null
