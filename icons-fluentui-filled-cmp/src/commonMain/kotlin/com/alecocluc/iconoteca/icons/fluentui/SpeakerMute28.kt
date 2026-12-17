package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerMute28: ImageVector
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
                moveToRelative(3.28f, 5.91f)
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
