package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerOff28: ImageVector
    get() {
        if (_SpeakerOff28 != null) {
            return _SpeakerOff28!!
        }
        _SpeakerOff28 = ImageVector.Builder(
            name = "SpeakerOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(5.72f, 5.73f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 12.26f)
                verticalLineToRelative(3.49f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.45f, 0f, 0.87f, 0.17f, 1.2f, 0.47f)
                lineToRelative(4.94f, 4.63f)
                curveToRelative(0.8f, 0.74f, 2.1f, 0.18f, 2.1f, -0.92f)
                verticalLineToRelative(-5.62f)
                lineToRelative(8.22f, 8.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(15f, 16.06f)
                verticalLineToRelative(6.55f)
                lineToRelative(-4.52f, -4.23f)
                curveToRelative(-0.6f, -0.57f, -1.4f, -0.88f, -2.22f, -0.88f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.79f, -1.75f, -1.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.96f, 0.78f, -1.74f, 1.75f, -1.74f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.35f, 0f, 0.7f, -0.06f, 1.02f, -0.17f)
                lineTo(15f, 16.06f)
                close()
                moveToRelative(-4.38f, -8.62f)
                lineToRelative(1.06f, 1.06f)
                lineTo(15f, 5.4f)
                verticalLineToRelative(6.42f)
                lineToRelative(1.5f, 1.5f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.1f, -1.3f, -1.67f, -2.1f, -0.92f)
                lineToRelative(-3.78f, 3.54f)
                close()
                moveToRelative(9.55f, 9.55f)
                lineToRelative(1.14f, 1.14f)
                arcToRelative(9.46f, 9.46f, 0f, false, false, -0.96f, -9.83f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.2f, 0.9f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 1.02f, 7.8f)
                close()
                moveToRelative(2.8f, 2.8f)
                lineToRelative(1.1f, 1.1f)
                arcTo(13.2f, 13.2f, 0f, false, false, 22.7f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.12f, 1f)
                arcToRelative(11.7f, 11.7f, 0f, false, true, 1.4f, 13.54f)
                close()
            }
        }.build()
        return _SpeakerOff28!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerOff28: ImageVector? = null
