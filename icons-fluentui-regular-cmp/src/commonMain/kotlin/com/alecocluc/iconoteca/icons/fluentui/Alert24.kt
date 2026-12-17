package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Alert24: ImageVector
    get() {
        if (_Alert24 != null) {
            return _Alert24!!
        }
        _Alert24 = ImageVector.Builder(
            name = "Alert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.25f)
                verticalLineToRelative(4.35f)
                lineToRelative(1.38f, 3.15f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.15f, 1.75f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0.18f)
                verticalLineToRelative(-0.18f)
                horizontalLineTo(4.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.14f, -1.75f)
                lineTo(4.5f, 13.6f)
                verticalLineTo(9.5f)
                curveTo(4.5f, 5.35f, 7.85f, 2f, 12f, 2f)
                close()
                moveToRelative(1.5f, 16.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0.15f)
                verticalLineToRelative(-0.15f)
                close()
                moveTo(12f, 3.5f)
                curveToRelative(-3.32f, 0f, -6f, 2.67f, -6f, 6f)
                verticalLineToRelative(4.4f)
                lineTo(4.66f, 17f)
                horizontalLineToRelative(14.7f)
                lineTo(18f, 13.9f)
                verticalLineTo(9.29f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, -6f, -5.78f)
                close()
            }
        }.build()
        return _Alert24!!
    }

@Suppress("ObjectPropertyName")
private var _Alert24: ImageVector? = null
