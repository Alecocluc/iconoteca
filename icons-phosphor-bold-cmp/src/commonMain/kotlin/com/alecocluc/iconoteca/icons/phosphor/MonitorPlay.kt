package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MonitorPlay: ImageVector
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
                moveTo(168f, 120f)
                arcToRelative(12f, 12f, 0f, false, true, -5.12f, 9.83f)
                lineToRelative(-40f, 28f)
                arcTo(12f, 12f, 0f, false, true, 104f, 148f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, 18.88f, -9.83f)
                lineToRelative(40f, 28f)
                arcTo(12f, 12f, 0f, false, true, 168f, 120f)
                close()
                moveToRelative(68f, -56f)
                verticalLineTo(176f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(28f, 28f, 0f, false, true, 236f, 64f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
                moveTo(160f, 216f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _MonitorPlay!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorPlay: ImageVector? = null
