package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerEdit20: ImageVector
    get() {
        if (_SpeakerEdit20 != null) {
            return _SpeakerEdit20!!
        }
        _SpeakerEdit20 = ImageVector.Builder(
            name = "SpeakerEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.68f, -0.73f)
                lineToRelative(-3.87f, 3.6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.1f, 6f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 6f, 2f, 6.67f, 2f, 7.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.13f)
                lineToRelative(2.83f, 2.63f)
                lineToRelative(0.15f, -0.6f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.5f)
                lineTo(12f, 12.95f)
                verticalLineTo(3f)
                close()
                moveToRelative(3.96f, 1.66f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, 1.99f, 4.46f)
                curveToRelative(-0.34f, -0.1f, -0.68f, -0.14f, -1.02f, -0.12f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, -1.72f, -3.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, -0.67f)
                close()
                moveToRelative(-1.2f, 2.59f)
                curveToRelative(0.41f, 0.72f, 0.65f, 1.5f, 0.72f, 2.27f)
                curveToRelative(-0.14f, 0.1f, -0.26f, 0.2f, -0.38f, 0.32f)
                lineToRelative(-0.63f, 0.63f)
                curveToRelative(0.1f, -0.92f, -0.08f, -1.87f, -0.58f, -2.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.87f, -0.5f)
                close()
                moveToRelative(-3.78f, 8.12f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.65f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.08f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.38f, 0.3f, -0.73f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _SpeakerEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerEdit20: ImageVector? = null
