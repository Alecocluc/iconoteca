package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardPulse24: ImageVector
    get() {
        if (_ClipboardPulse24 != null) {
            return _ClipboardPulse24!!
        }
        _ClipboardPulse24 = ImageVector.Builder(
            name = "ClipboardPulse24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2.26f)
                lineToRelative(-0.99f, -1.65f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.07f, 0.12f)
                lineToRelative(-0.5f, 1.02f)
                lineToRelative(-1.25f, -4.23f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.25f, -0.3f)
                lineTo(6.17f, 13f)
                horizontalLineTo(4f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                close()
                moveToRelative(3.5f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(3f, 13f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.66f, 0f, 1.27f, -0.37f, 1.57f, -0.97f)
                lineToRelative(1f, -2.02f)
                lineToRelative(1.25f, 4.23f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.25f, 0.3f)
                lineToRelative(1.08f, -2.18f)
                curveToRelative(0.33f, 0.4f, 0.82f, 0.64f, 1.35f, 0.64f)
                close()
                moveToRelative(-5.78f, -7.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, -0.13f)
                lineTo(6.8f, 14f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.54f, -0.16f, 0.67f, -0.41f)
                lineToRelative(2.15f, -4.3f)
                lineToRelative(1.96f, 6.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.13f)
                lineToRelative(1.88f, -3.78f)
                lineToRelative(0.8f, 1.33f)
                curveToRelative(0.13f, 0.22f, 0.38f, 0.36f, 0.64f, 0.36f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.08f)
                lineToRelative(-1.28f, -2.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.31f, 0.05f)
                lineToRelative(-1.65f, 3.3f)
                lineToRelative(-1.96f, -6.67f)
                close()
            }
        }.build()
        return _ClipboardPulse24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardPulse24: ImageVector? = null
