package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerOff24: ImageVector
    get() {
        if (_SpeakerOff24 != null) {
            return _SpeakerOff24!!
        }
        _SpeakerOff24 = ImageVector.Builder(
            name = "SpeakerOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(6.44f, 7.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 7.5f, 2f, 8.5f, 2f, 9.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.68f)
                curveToRelative(0.18f, 0f, 0.36f, 0.06f, 0.5f, 0.19f)
                lineToRelative(4.49f, 3.99f)
                curveToRelative(0.8f, 0.72f, 2.08f, 0.14f, 2.08f, -0.93f)
                verticalLineToRelative(-3.69f)
                lineToRelative(5.72f, 5.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(13.86f, 11.74f)
                lineToRelative(1.14f, 1.14f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, -0.12f, -6.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.32f, 0.72f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, 0.3f, 4.57f)
                close()
                moveToRelative(2.25f, 2.25f)
                lineToRelative(1.1f, 1.09f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -0.45f, -11.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.2f, 0.9f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, 0.55f, 9.26f)
                close()
                moveTo(9.52f, 6.34f)
                lineTo(15f, 11.82f)
                verticalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.08f, -0.93f)
                lineToRelative(-3.4f, 3.02f)
                close()
            }
        }.build()
        return _SpeakerOff24!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerOff24: ImageVector? = null
