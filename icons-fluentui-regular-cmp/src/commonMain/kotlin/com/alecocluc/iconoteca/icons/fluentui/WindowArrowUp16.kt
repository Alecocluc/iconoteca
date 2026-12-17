package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowArrowUp16: ImageVector
    get() {
        if (_WindowArrowUp16 != null) {
            return _WindowArrowUp16!!
        }
        _WindowArrowUp16 = ImageVector.Builder(
            name = "WindowArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(2.1f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(0.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, -2.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(11f, 10.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.14f)
                close()
            }
        }.build()
        return _WindowArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowArrowUp16: ImageVector? = null
