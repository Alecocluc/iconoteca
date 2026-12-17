package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertBadge32: ImageVector
    get() {
        if (_AlertBadge32 != null) {
            return _AlertBadge32!!
        }
        _AlertBadge32 = ImageVector.Builder(
            name = "AlertBadge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.93f, 4.83f)
                arcTo(1f, 1f, 0f, false, false, 6f, 24f)
                horizontalLineToRelative(6f)
                arcToRelative(3.99f, 3.99f, 0f, true, false, 8f, 0f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.93f, -1.37f)
                lineTo(25f, 17.8f)
                verticalLineTo(13.4f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(4.6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.07f, 0.38f)
                lineTo(24.52f, 22f)
                horizontalLineTo(7.48f)
                lineToRelative(1.45f, -3.63f)
                arcTo(1f, 1f, 0f, false, false, 9f, 18f)
                verticalLineToRelative(-5f)
                arcToRelative(7f, 7f, 0f, false, true, 10.89f, -5.82f)
                curveToRelative(0.27f, -0.63f, 0.68f, -1.17f, 1.2f, -1.6f)
                arcTo(8.96f, 8.96f, 0f, false, false, 16f, 4f)
                close()
                moveToRelative(2f, 20f)
                curveToRelative(0f, 1.11f, -0.89f, 2f, -2f, 2f)
                curveToRelative(-1.11f, 0f, -2f, -0.89f, -2f, -2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(6f, -12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
        }.build()
        return _AlertBadge32!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge32: ImageVector? = null
