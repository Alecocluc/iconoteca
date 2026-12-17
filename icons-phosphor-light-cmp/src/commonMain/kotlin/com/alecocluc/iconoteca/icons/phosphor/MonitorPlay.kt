package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MonitorPlay: ImageVector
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
                moveTo(163.33f, 115f)
                lineToRelative(-48f, -32f)
                arcTo(6f, 6f, 0f, false, false, 106f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, 5f)
                lineToRelative(48f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10f)
                close()
                moveTo(118f, 140.79f)
                verticalLineTo(99.21f)
                lineTo(149.18f, 120f)
                close()
                moveTo(208f, 42f)
                horizontalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 26f, 64f)
                verticalLineTo(176f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(208f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(64f)
                arcTo(22f, 22f, 0f, false, false, 208f, 42f)
                close()
                moveToRelative(10f, 134f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(64f)
                arcTo(10f, 10f, 0f, false, true, 48f, 54f)
                horizontalLineTo(208f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveToRelative(-52f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 224f)
                close()
            }
        }.build()
        return _MonitorPlay!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorPlay: ImageVector? = null
