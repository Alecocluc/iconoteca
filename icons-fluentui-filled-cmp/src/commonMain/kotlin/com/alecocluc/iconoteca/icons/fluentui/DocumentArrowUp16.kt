package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentArrowUp16: ImageVector
    get() {
        if (_DocumentArrowUp16 != null) {
            return _DocumentArrowUp16!!
        }
        _DocumentArrowUp16 = ImageVector.Builder(
            name = "DocumentArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 1f, 4f, 1.67f, 4f, 2.5f)
                verticalLineToRelative(2.7f)
                arcTo(5.5f, 5.5f, 0f, false, true, 8.66f, 15f)
                horizontalLineToRelative(3.84f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(5.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(2.35f, -4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(6f, 9.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9.7f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.14f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _DocumentArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowUp16: ImageVector? = null
