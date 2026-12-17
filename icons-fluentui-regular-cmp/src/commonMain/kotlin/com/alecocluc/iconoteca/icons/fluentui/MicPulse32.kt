package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulse32: ImageVector
    get() {
        if (_MicPulse32 != null) {
            return _MicPulse32!!
        }
        _MicPulse32 = ImageVector.Builder(
            name = "MicPulse32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 5.06f, 5.93f)
                curveToRelative(0.08f, -0.68f, 0.24f, -1.34f, 0.46f, -1.96f)
                arcTo(4f, 4f, 0f, false, true, 11f, 16f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(6.94f)
                curveToRelative(0.63f, -0.32f, 1.3f, -0.56f, 2f, -0.72f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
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
                moveToRelative(16f, 14.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(-1.59f, -11.25f)
                curveToRelative(0.32f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(1.39f, 3.98f)
                lineToRelative(1.04f, -2.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.41f, -0.01f)
                lineToRelative(0.57f, 1.53f)
                horizontalLineToRelative(0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(26f)
                curveToRelative(-0.31f, 0f, -0.6f, -0.2f, -0.7f, -0.49f)
                lineToRelative(-0.03f, -0.07f)
                lineToRelative(-1.06f, 3.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-1.43f, -4.08f)
                lineToRelative(-0.43f, 1.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0.48f)
                horizontalLineToRelative(-1.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.96f)
                lineToRelative(1f, -2.54f)
                curveToRelative(0.1f, -0.3f, 0.39f, -0.49f, 0.7f, -0.48f)
                close()
            }
        }.build()
        return _MicPulse32!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulse32: ImageVector? = null
