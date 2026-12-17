package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulse16: ImageVector
    get() {
        if (_MicPulse16 != null) {
            return _MicPulse16!!
        }
        _MicPulse16 = ImageVector.Builder(
            name = "MicPulse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(0.7f)
                curveToRelative(-0.35f, 0.1f, -0.68f, 0.24f, -1f, 0.4f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.31f, 0.1f, 0.6f, 0.26f, 0.84f)
                curveToRelative(-0.12f, 0.37f, -0.2f, 0.77f, -0.24f, 1.18f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 8f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(1.32f, 7.84f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.28f, -1.16f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.32f, 4.34f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.56f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-0.59f, 1.37f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.3f)
                lineToRelative(0.22f, -0.5f)
                lineToRelative(0.64f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.93f, 0.02f)
                lineToRelative(0.68f, -1.68f)
                lineToRelative(0.2f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.26f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.41f)
                lineTo(12f, 9.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0.05f)
                lineToRelative(-0.58f, 1.44f)
                lineToRelative(-0.63f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, -0.33f)
                close()
            }
        }.build()
        return _MicPulse16!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulse16: ImageVector? = null
