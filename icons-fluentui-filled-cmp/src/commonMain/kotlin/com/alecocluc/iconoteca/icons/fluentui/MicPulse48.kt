package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicPulse48: ImageVector
    get() {
        if (_MicPulse48 != null) {
            return _MicPulse48!!
        }
        _MicPulse48 = ImageVector.Builder(
            name = "MicPulse48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, false, false, 8.35f, 8f)
                arcTo(13.03f, 13.03f, 0f, false, true, 30f, 23f)
                verticalLineTo(12f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                close()
                moveToRelative(0f, 31.25f)
                curveToRelative(0.03f, 1.68f, 0.39f, 3.29f, 1f, 4.76f)
                verticalLineToRelative(2.74f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-5.08f)
                arcTo(14f, 14f, 0f, false, true, 8f, 23.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcTo(11.5f, 11.5f, 0f, false, false, 22f, 35.25f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-13.98f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, -0.95f, 0.64f)
                lineToRelative(-1.7f, 4.4f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2.04f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, -0.64f)
                lineToRelative(0.97f, -2.51f)
                lineToRelative(2.6f, 7.44f)
                arcToRelative(1f, 1f, 0f, false, false, 1.89f, 0.02f)
                lineToRelative(2.2f, -5.85f)
                lineToRelative(0.47f, 0.95f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, 0.55f)
                lineToRelative(2f, 0.03f)
                arcToRelative(1f, 1f, 0f, true, false, 0.04f, -2f)
                lineToRelative(-1.4f, -0.02f)
                lineToRelative(-1.23f, -2.46f)
                arcToRelative(1f, 1f, 0f, false, false, -1.83f, 0.1f)
                lineToRelative(-2.03f, 5.42f)
                lineToRelative(-2.59f, -7.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.92f, -0.67f)
                close()
            }
        }.build()
        return _MicPulse48!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulse48: ImageVector? = null
