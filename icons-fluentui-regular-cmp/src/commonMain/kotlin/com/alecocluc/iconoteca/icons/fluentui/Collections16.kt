package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Collections16: ImageVector
    get() {
        if (_Collections16 != null) {
            return _Collections16!!
        }
        _Collections16 = ImageVector.Builder(
            name = "Collections16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.09f, 5.18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.76f, -3.06f)
                lineTo(6.72f, 1.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.06f, 1.76f)
                lineTo(10.35f, 5f)
                horizontalLineTo(9.32f)
                lineToRelative(-0.5f, -1.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.84f, -1.06f)
                lineTo(3.1f, 3.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.06f, 1.83f)
                lineTo(3.1f, 8.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.83f, 1.06f)
                lineTo(5f, 9.83f)
                verticalLineToRelative(1.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.88f, -1.81f)
                lineTo(1.1f, 5.18f)
                close()
                moveTo(8f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveTo(7f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                close()
                moveToRelative(4f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _Collections16!!
    }

@Suppress("ObjectPropertyName")
private var _Collections16: ImageVector? = null
