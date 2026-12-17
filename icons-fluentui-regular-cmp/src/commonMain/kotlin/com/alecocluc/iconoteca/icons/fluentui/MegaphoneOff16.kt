package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneOff16: ImageVector
    get() {
        if (_MegaphoneOff16 != null) {
            return _MegaphoneOff16!!
        }
        _MegaphoneOff16 = ImageVector.Builder(
            name = "MegaphoneOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.3f, 14f)
                lineToRelative(0.85f, 0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.3f, 5.02f)
                lineToRelative(-2.29f, 0.78f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 7.22f)
                verticalLineToRelative(1.56f)
                curveToRelative(0f, 0.65f, 0.4f, 1.22f, 1.02f, 1.42f)
                lineToRelative(1.98f, 0.68f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, 5.87f, 0.87f)
                lineToRelative(3.15f, 1.07f)
                lineToRelative(0.27f, 0.06f)
                close()
                moveToRelative(-1.56f, -1.55f)
                lineToRelative(-9.4f, -3.2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 8.79f)
                verticalLineTo(7.22f)
                curveToRelative(0f, -0.22f, 0.14f, -0.4f, 0.34f, -0.48f)
                lineToRelative(2.76f, -0.93f)
                lineToRelative(6.64f, 6.64f)
                close()
                moveToRelative(-2.82f, 0.1f)
                arcTo(2f, 2f, 0f, false, true, 5f, 12f)
                verticalLineToRelative(-0.78f)
                lineToRelative(3.92f, 1.33f)
                close()
                moveTo(14f, 3.5f)
                verticalLineToRelative(8.38f)
                lineToRelative(0.96f, 0.96f)
                curveToRelative(0.03f, -0.1f, 0.04f, -0.21f, 0.04f, -0.33f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.03f, -1f, -1.76f, -1.98f, -1.43f)
                lineToRelative(-6.6f, 2.23f)
                lineToRelative(0.8f, 0.79f)
                lineToRelative(6.12f, -2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0.47f)
                close()
            }
        }.build()
        return _MegaphoneOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneOff16: ImageVector? = null
