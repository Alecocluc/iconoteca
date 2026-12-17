package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulse28: ImageVector
    get() {
        if (_MicPulse28 != null) {
            return _MicPulse28!!
        }
        _MicPulse28 = ImageVector.Builder(
            name = "MicPulse28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.65f, 4.5f)
                curveToRelative(0.11f, -0.55f, 0.28f, -1.08f, 0.5f, -1.57f)
                arcTo(3f, 3f, 0f, false, true, 10f, 14.5f)
                verticalLineToRelative(-8f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(8f)
                curveToRelative(0.46f, -0.35f, 0.96f, -0.64f, 1.5f, -0.88f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 13f, 2f)
                close()
                moveToRelative(0f, 19f)
                horizontalLineToRelative(0.02f)
                curveToRelative(0.06f, 0.99f, 0.32f, 1.93f, 0.73f, 2.77f)
                verticalLineToRelative(1.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.78f)
                arcTo(8f, 8f, 0f, false, true, 5f, 14.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.75f)
                arcTo(6.5f, 6.5f, 0f, false, false, 13f, 21f)
                close()
                moveToRelative(14f, -0.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-8f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.34f)
                lineToRelative(-0.9f, 2.68f)
                horizontalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.34f)
                lineToRelative(0.52f, -1.53f)
                lineToRelative(1.05f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.95f, 0.03f)
                lineToRelative(1.1f, -2.93f)
                lineToRelative(0.48f, 0.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.28f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.19f)
                lineToRelative(-0.86f, -1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0.04f)
                lineToRelative(-0.98f, 2.62f)
                lineToRelative(-1.07f, -3.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.36f)
                close()
            }
        }.build()
        return _MicPulse28!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulse28: ImageVector? = null
