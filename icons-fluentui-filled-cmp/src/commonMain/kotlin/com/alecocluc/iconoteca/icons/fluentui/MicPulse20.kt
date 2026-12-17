package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicPulse20: ImageVector
    get() {
        if (_MicPulse20 != null) {
            return _MicPulse20!!
        }
        _MicPulse20 = ImageVector.Builder(
            name = "MicPulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5f, 5.48f)
                verticalLineToRelative(2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.7f)
                curveToRelative(-0.32f, -0.7f, -0.5f, -1.48f, -0.5f, -2.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 10f)
                close()
                moveTo(12f, 5f)
                verticalLineToRelative(4.6f)
                arcTo(5.51f, 5.51f, 0f, false, false, 9.2f, 13f)
                arcTo(3.02f, 3.02f, 0f, false, true, 6f, 10f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(7f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-5.56f, -2f)
                curveToRelative(0.21f, 0f, 0.39f, 0.14f, 0.46f, 0.33f)
                lineToRelative(0.63f, 1.76f)
                lineToRelative(0.58f, -1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, -0.05f)
                lineToRelative(0.58f, 1.07f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, -0.27f)
                lineToRelative(-0.21f, -0.39f)
                lineToRelative(-0.68f, 1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.02f)
                lineToRelative(-0.64f, -1.8f)
                lineToRelative(-0.22f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.3f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.38f)
                lineToRelative(0.59f, -1.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.3f)
                close()
            }
        }.build()
        return _MicPulse20!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulse20: ImageVector? = null
