package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardOff24: ImageVector
    get() {
        if (_ClipboardOff24 != null) {
            return _ClipboardOff24!!
        }
        _ClipboardOff24 = ImageVector.Builder(
            name = "ClipboardOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-0.98f, -0.98f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.99f, 1.2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.35f, 0.08f, -0.68f, 0.22f, -0.97f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(5.5f, 19.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.19f)
                lineToRelative(-13f, -13f)
                verticalLineToRelative(13.19f)
                close()
                moveTo(13.75f, 2f)
                curveToRelative(1.16f, 0f, 2.11f, 0.88f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(10.57f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(-0.4f, 0.6f, -1.09f, 1f, -1.87f, 1f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.23f, 0f, -0.46f, -0.04f, -0.67f, -0.1f)
                lineTo(7.18f, 4f)
                horizontalLineToRelative(0.83f)
                curveToRelative(0.13f, -1.12f, 1.08f, -2f, 2.24f, -2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _ClipboardOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardOff24: ImageVector? = null
