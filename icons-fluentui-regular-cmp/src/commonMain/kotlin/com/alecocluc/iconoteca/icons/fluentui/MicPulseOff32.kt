package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulseOff32: ImageVector
    get() {
        if (_MicPulseOff32 != null) {
            return _MicPulseOff32!!
        }
        _MicPulseOff32 = ImageVector.Builder(
            name = "MicPulseOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 10.41f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 5.06f, 5.93f)
                curveToRelative(0.08f, -0.68f, 0.24f, -1.34f, 0.46f, -1.96f)
                arcTo(4f, 4f, 0f, false, true, 11f, 16f)
                verticalLineToRelative(-3.59f)
                lineToRelative(6.04f, 6.04f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 10.51f, 10.51f)
                lineToRelative(0.74f, 0.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineTo(9f, 10.4f)
                close()
                moveToRelative(15.37f, 15.37f)
                lineToRelative(-0.16f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-1.1f, -3.14f)
                lineToRelative(2.68f, 2.67f)
                close()
                moveToRelative(-3.18f, -3.17f)
                lineToRelative(-0.26f, 0.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0.48f)
                horizontalLineToRelative(-1.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.96f)
                lineToRelative(0.32f, -0.82f)
                lineToRelative(1.16f, 1.16f)
                close()
                moveToRelative(-1.42f, -6.38f)
                lineToRelative(4.7f, 4.7f)
                lineToRelative(0.07f, -0.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.41f, -0.01f)
                lineToRelative(0.57f, 1.53f)
                horizontalLineToRelative(0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.06f, 1.5f)
                lineToRelative(2.46f, 2.46f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -10f, -10f)
                close()
                moveTo(9.39f, 5.86f)
                lineToRelative(1.64f, 1.63f)
                arcTo(4f, 4f, 0f, false, true, 19f, 8f)
                verticalLineToRelative(6.94f)
                curveToRelative(0.63f, -0.32f, 1.3f, -0.56f, 2f, -0.72f)
                verticalLineTo(8f)
                arcTo(6f, 6f, 0f, false, false, 9.4f, 5.86f)
                close()
                moveTo(7f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 7.05f, 7.94f)
                curveToRelative(0.18f, 1.78f, 0.89f, 3.4f, 1.95f, 4.72f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.05f)
                arcTo(10f, 10f, 0f, false, true, 5f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
            }
        }.build()
        return _MicPulseOff32!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulseOff32: ImageVector? = null
