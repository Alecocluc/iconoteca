package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerMute24: ImageVector
    get() {
        if (_SpeakerMute24 != null) {
            return _SpeakerMute24!!
        }
        _SpeakerMute24 = ImageVector.Builder(
            name = "SpeakerMute24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 3.32f)
                curveToRelative(0.8f, -0.72f, 2.08f, -0.15f, 2.08f, 0.93f)
                verticalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.08f, 0.93f)
                lineToRelative(-4.5f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.49f, -0.18f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 16.5f, 2f, 15.49f, 2f, 14.25f)
                verticalLineToRelative(-4.5f)
                curveTo(2f, 8.5f, 3f, 7.5f, 4.25f, 7.5f)
                horizontalLineToRelative(3.68f)
                curveToRelative(0.18f, 0f, 0.36f, -0.07f, 0.5f, -0.2f)
                lineToRelative(4.49f, -3.98f)
                close()
                moveToRelative(0.58f, 1.49f)
                lineTo(9.42f, 8.43f)
                curveToRelative(-0.4f, 0.37f, -0.94f, 0.57f, -1.49f, 0.57f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.68f)
                curveToRelative(0.55f, 0f, 1.08f, 0.2f, 1.5f, 0.56f)
                lineToRelative(4.07f, 3.63f)
                verticalLineTo(4.8f)
                close()
                moveToRelative(2.72f, 4.4f)
                curveToRelative(0.3f, -0.28f, 0.77f, -0.28f, 1.06f, 0f)
                lineTo(19f, 10.95f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(20.06f, 12f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(19f, 13.06f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(17.94f, 12f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _SpeakerMute24!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerMute24: ImageVector? = null
