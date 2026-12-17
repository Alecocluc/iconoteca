package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PortHdmi20: ImageVector
    get() {
        if (_PortHdmi20 != null) {
            return _PortHdmi20!!
        }
        _PortHdmi20 = ImageVector.Builder(
            name = "PortHdmi20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.85f, 7.44f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.91f, 7f)
                horizontalLineToRelative(8.18f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.41f, 2.41f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineToRelative(0.59f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-13f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-0.59f)
                curveToRelative(0f, -0.4f, 0.16f, -0.78f, 0.44f, -1.06f)
                lineToRelative(2.41f, -2.41f)
                close()
                moveTo(5.91f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.15f)
                lineToRelative(-2.41f, 2.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                verticalLineToRelative(0.59f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2.41f, -2.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.15f)
                horizontalLineTo(5.9f)
                close()
                moveTo(6f, 10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 10f)
                close()
            }
        }.build()
        return _PortHdmi20!!
    }

@Suppress("ObjectPropertyName")
private var _PortHdmi20: ImageVector? = null
