package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Counter20: ImageVector
    get() {
        if (_Counter20 != null) {
            return _Counter20!!
        }
        _Counter20 = ImageVector.Builder(
            name = "Counter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(10f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -1.99f, -1.8f)
                lineTo(2f, 14f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveTo(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6.5f, 11f)
                horizontalLineTo(14f)
                verticalLineToRelative(-3.38f)
                curveToRelative(-0.24f, 0.14f, -0.54f, 0.28f, -0.88f, 0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, -0.98f)
                arcToRelative(2.21f, 2.21f, 0f, false, false, 1.2f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0.27f)
                verticalLineTo(15f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(11f)
                close()
                moveTo(13f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Counter20!!
    }

@Suppress("ObjectPropertyName")
private var _Counter20: ImageVector? = null
