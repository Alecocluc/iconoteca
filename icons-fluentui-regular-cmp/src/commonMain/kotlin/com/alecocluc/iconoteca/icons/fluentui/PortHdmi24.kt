package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PortHdmi24: ImageVector
    get() {
        if (_PortHdmi24 != null) {
            return _PortHdmi24!!
        }
        _PortHdmi24 = ImageVector.Builder(
            name = "PortHdmi24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.41f, 11.41f)
                lineTo(18.6f, 8.6f)
                arcTo(2f, 2f, 0f, false, false, 17.17f, 8f)
                horizontalLineTo(6.83f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.59f)
                lineTo(2.6f, 11.4f)
                arcTo(2f, 2f, 0f, false, false, 2f, 12.83f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.17f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                close()
                moveTo(20.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.36f)
                lineToRelative(2.82f, -2.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, -0.15f)
                horizontalLineToRelative(10.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.15f)
                lineToRelative(2.82f, 2.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.36f)
                verticalLineTo(14f)
                close()
                moveToRelative(-4.25f, -2.75f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _PortHdmi24!!
    }

@Suppress("ObjectPropertyName")
private var _PortHdmi24: ImageVector? = null
