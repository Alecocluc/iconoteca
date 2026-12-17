package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorHover32: ImageVector
    get() {
        if (_CursorHover32 != null) {
            return _CursorHover32!!
        }
        _CursorHover32 = ImageVector.Builder(
            name = "CursorHover32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, false, true, -2.33f, 3.64f)
                arcToRelative(3f, 3f, 0f, false, false, -0.55f, -0.76f)
                lineToRelative(-0.89f, -0.9f)
                arcTo(2f, 2f, 0f, false, false, 28f, 20f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(10f)
                close()
                moveToRelative(15.7f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, 0.7f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1.8f, 0.6f)
                lineToRelative(2.7f, -3.6f)
                horizontalLineTo(25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, -1.7f)
                lineToRelative(-8f, -8f)
                close()
                moveTo(18f, 26f)
                verticalLineToRelative(-6.59f)
                lineTo(22.59f, 24f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 0.4f)
                lineTo(18f, 26f)
                close()
            }
        }.build()
        return _CursorHover32!!
    }

@Suppress("ObjectPropertyName")
private var _CursorHover32: ImageVector? = null
