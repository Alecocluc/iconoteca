package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopOff24: ImageVector
    get() {
        if (_DesktopOff24 != null) {
            return _DesktopOff24!!
        }
        _DesktopOff24 = ImageVector.Builder(
            name = "DesktopOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.4f, 0.4f)
                curveTo(2.25f, 4.1f, 2f, 4.65f, 2f, 5.26f)
                verticalLineToRelative(10.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.26f, 18f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.49f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(1.44f)
                lineToRelative(3.78f, 3.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(22f, 15.75f)
                curveToRelative(0f, 0.83f, -0.45f, 1.56f, -1.12f, 1.95f)
                lineTo(6.18f, 3f)
                horizontalLineToRelative(13.57f)
                curveToRelative(1.19f, 0f, 2.16f, 0.92f, 2.24f, 2.1f)
                verticalLineToRelative(10.65f)
                close()
                moveTo(14f, 18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(18f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _DesktopOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopOff24: ImageVector? = null
