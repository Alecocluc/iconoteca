package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertBadge16: ImageVector
    get() {
        if (_AlertBadge16 != null) {
            return _AlertBadge16!!
        }
        _AlertBadge16 = ImageVector.Builder(
            name = "AlertBadge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(7f)
                curveToRelative(-0.36f, 0f, -0.7f, -0.07f, -1f, -0.2f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.06f, 0.01f, 0.12f, 0.04f, 0.18f)
                lineToRelative(0.72f, 1.82f)
                horizontalLineTo(3.74f)
                lineToRelative(0.72f, -1.82f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4.5f, 9f)
                verticalLineTo(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.62f, -2.78f)
                curveToRelative(0.11f, -0.33f, 0.28f, -0.62f, 0.5f, -0.87f)
                arcTo(4.48f, 4.48f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(1f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(2.37f, -8.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.03f, 1.93f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0.03f, -1.93f)
                close()
            }
        }.build()
        return _AlertBadge16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge16: ImageVector? = null
