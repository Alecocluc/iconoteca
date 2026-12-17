package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicPulseOff24: ImageVector
    get() {
        if (_MicPulseOff24 != null) {
            return _MicPulseOff24!!
        }
        _MicPulseOff24 = ImageVector.Builder(
            name = "MicPulseOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 8.06f)
                verticalLineTo(12f)
                arcToRelative(4f, 4f, 0f, false, false, 4.17f, 4f)
                curveToRelative(0.23f, -0.94f, 0.65f, -1.8f, 1.23f, -2.54f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 7.72f, 7.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.94f, -1.16f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(7f, 8.06f)
                close()
                moveToRelative(11.14f, 11.15f)
                lineToRelative(-0.17f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.02f)
                lineToRelative(-0.79f, -2.36f)
                lineToRelative(1.9f, 1.9f)
                close()
                moveToRelative(-2.34f, -2.35f)
                lineToRelative(-0.34f, 0.83f)
                arcTo(0.5f, 0.5f, 0f, false, true, 15f, 18f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.66f)
                lineToRelative(0.37f, -0.91f)
                lineToRelative(0.77f, 0.77f)
                close()
                moveToRelative(-0.26f, -4.5f)
                lineToRelative(7.1f, 7.1f)
                arcTo(5.49f, 5.49f, 0f, false, false, 17.5f, 12f)
                curveToRelative(-0.69f, 0f, -1.35f, 0.13f, -1.96f, 0.36f)
                close()
                moveTo(7.41f, 4.23f)
                lineToRelative(7.37f, 7.37f)
                lineToRelative(0.22f, -0.1f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -7.59f, -1.77f)
                close()
                moveTo(11f, 17.5f)
                curveToRelative(0f, 1.1f, 0.27f, 2.13f, 0.75f, 3.03f)
                verticalLineToRelative(0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-2.37f)
                arcTo(6.75f, 6.75f, 0f, false, true, 4f, 12.48f)
                verticalLineToRelative(-0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(0.6f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.03f, 5.25f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _MicPulseOff24!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulseOff24: ImageVector? = null
