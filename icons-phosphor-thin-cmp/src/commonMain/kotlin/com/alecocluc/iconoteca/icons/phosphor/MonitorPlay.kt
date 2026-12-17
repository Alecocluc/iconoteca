package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MonitorPlay: ImageVector
    get() {
        if (_MonitorPlay != null) {
            return _MonitorPlay!!
        }
        _MonitorPlay = ImageVector.Builder(
            name = "MonitorPlay",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.22f, 116.67f)
                lineToRelative(-48f, -32f)
                arcTo(4f, 4f, 0f, false, false, 108f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 2.11f, 3.53f)
                arcToRelative(4f, 4f, 0f, false, false, 4.11f, -0.2f)
                lineToRelative(48f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.66f)
                close()
                moveTo(116f, 144.53f)
                verticalLineTo(95.47f)
                lineTo(152.79f, 120f)
                close()
                moveTo(208f, 44f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 64f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 208f, 44f)
                close()
                moveToRelative(12f, 132f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 48f, 52f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveToRelative(-56f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 224f)
                close()
            }
        }.build()
        return _MonitorPlay!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorPlay: ImageVector? = null
