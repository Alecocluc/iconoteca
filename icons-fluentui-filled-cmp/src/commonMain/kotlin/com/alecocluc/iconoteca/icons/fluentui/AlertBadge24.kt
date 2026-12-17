package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertBadge24: ImageVector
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
                moveTo(18.5f, 9f)
                curveToRelative(0.34f, 0f, 0.66f, -0.05f, 0.97f, -0.14f)
                curveToRelative(0.02f, 0.21f, 0.03f, 0.43f, 0.03f, 0.64f)
                verticalLineToRelative(4f)
                lineToRelative(1.42f, 3.16f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.87f, 1.34f)
                horizontalLineTo(3.95f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.86f, -1.34f)
                lineTo(4.5f, 13.5f)
                verticalLineTo(9.24f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 11.44f, -6.12f)
                arcTo(3.49f, 3.49f, 0f, false, false, 18.5f, 9f)
                close()
                moveToRelative(-3.54f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, -5.92f, 0f)
                horizontalLineToRelative(5.92f)
                close()
                moveTo(18.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _AlertBadge24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge24: ImageVector? = null
