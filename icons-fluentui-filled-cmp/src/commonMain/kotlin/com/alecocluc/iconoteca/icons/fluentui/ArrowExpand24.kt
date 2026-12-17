package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExpand24: ImageVector
    get() {
        if (_ArrowExpand24 != null) {
            return _ArrowExpand24!!
        }
        _ArrowExpand24 = ImageVector.Builder(
            name = "ArrowExpand24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.67f, 14.92f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 1.42f)
                lineTo(6.41f, 19f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.89f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1.6f)
                lineToRelative(2.67f, -2.68f)
                close()
                moveTo(16f, 21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.59f)
                lineToRelative(-2.67f, -2.66f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineTo(19f, 17.6f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.89f, -0.99f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(8f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6.42f)
                lineToRelative(2.66f, 2.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 1.32f)
                lineToRelative(-0.09f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 0f)
                lineTo(5f, 6.4f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-2.66f, 2.67f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.09f)
                lineToRelative(-0.1f, -0.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineTo(17.6f, 5f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -0.99f, -0.88f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _ArrowExpand24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExpand24: ImageVector? = null
