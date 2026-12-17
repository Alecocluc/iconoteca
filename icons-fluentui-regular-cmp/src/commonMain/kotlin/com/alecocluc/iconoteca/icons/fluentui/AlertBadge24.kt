package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertBadge24: ImageVector
    get() {
        if (_AlertBadge24 != null) {
            return _AlertBadge24!!
        }
        _AlertBadge24 = ImageVector.Builder(
            name = "AlertBadge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 2f)
                curveToRelative(1.45f, 0f, 2.8f, 0.4f, 3.95f, 1.11f)
                curveToRelative(-0.35f, 0.37f, -0.61f, 0.8f, -0.77f, 1.29f)
                arcToRelative(6f, 6f, 0f, false, false, -9.2f, 5.1f)
                verticalLineToRelative(4.4f)
                lineTo(4.64f, 17f)
                horizontalLineToRelative(14.72f)
                lineTo(18f, 13.9f)
                verticalLineTo(9.28f)
                lineToRelative(-0.03f, -0.32f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, 1.5f, -0.1f)
                lineToRelative(0.02f, 0.38f)
                verticalLineToRelative(4.35f)
                lineToRelative(1.39f, 3.16f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.15f, 1.75f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0.17f)
                verticalLineToRelative(-0.18f)
                horizontalLineTo(4.24f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.15f, -1.74f)
                lineToRelative(1.38f, -3.16f)
                verticalLineTo(9.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, -7.5f)
                close()
                moveToRelative(1.5f, 16.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0.14f)
                verticalLineToRelative(-0.15f)
                close()
                moveToRelative(2.54f, -13.45f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -2.47f, 2.05f)
                close()
            }
        }.build()
        return _AlertBadge24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge24: ImageVector? = null
