package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulse24: ImageVector
    get() {
        if (_MicPulse24 != null) {
            return _MicPulse24!!
        }
        _MicPulse24 = ImageVector.Builder(
            name = "MicPulse24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(15f, 6f)
                verticalLineToRelative(5.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.53f, 0.9f)
                curveToRelative(0.02f, -0.13f, 0.03f, -0.26f, 0.03f, -0.4f)
                verticalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.3f, 2.37f)
                curveToRelative(-0.28f, 0.5f, -0.49f, 1.05f, -0.63f, 1.63f)
                horizontalLineTo(11f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                close()
                moveToRelative(8f, 11.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-6.99f, -3f)
                curveToRelative(0.21f, 0f, 0.4f, 0.14f, 0.46f, 0.34f)
                lineTo(17.53f, 18f)
                lineToRelative(1f, -2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, -0.04f)
                lineTo(20.3f, 17f)
                horizontalLineTo(21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.28f)
                lineToRelative(-0.48f, -0.97f)
                lineToRelative(-1.1f, 2.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.02f)
                lineToRelative(-1.07f, -3.2f)
                lineToRelative(-0.5f, 1.23f)
                arcTo(0.5f, 0.5f, 0f, false, true, 15f, 18f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.66f)
                lineToRelative(0.88f, -2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.31f)
                close()
            }
        }.build()
        return _MicPulse24!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulse24: ImageVector? = null
