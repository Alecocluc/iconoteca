package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MonitorPlay: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 48f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 64f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 208f, 48f)
                close()
                moveTo(112f, 152f)
                verticalLineTo(88f)
                lineToRelative(48f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 64f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(8f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 224f)
                close()
                moveToRelative(-3.56f, -110.66f)
                lineToRelative(-48f, -32f)
                arcTo(8f, 8f, 0f, false, false, 104f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 12.44f, 6.66f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(120f, 137.05f)
                verticalLineTo(103f)
                lineToRelative(25.58f, 17f)
                close()
            }
        }.build()
        return _MonitorPlay!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorPlay: ImageVector? = null
