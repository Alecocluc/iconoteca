package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MonitorPlay: ImageVector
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
                moveTo(168f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 224f)
                close()
                moveTo(232f, 64f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, true, 48f, 40f)
                horizontalLineTo(208f)
                arcTo(24f, 24f, 0f, false, true, 232f, 64f)
                close()
                moveToRelative(-68f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -3.71f, -6.75f)
                lineToRelative(-44f, -28f)
                arcTo(8f, 8f, 0f, false, false, 104f, 92f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 12.29f, 6.75f)
                lineToRelative(44f, -28f)
                arcTo(8f, 8f, 0f, false, false, 164f, 120f)
                close()
            }
        }.build()
        return _MonitorPlay!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorPlay: ImageVector? = null
