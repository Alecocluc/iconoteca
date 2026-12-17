package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Diversity16: ImageVector
    get() {
        if (_Diversity16 != null) {
            return _Diversity16!!
        }
        _Diversity16 = ImageVector.Builder(
            name = "Diversity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.47f, 1.45f)
                arcToRelative(1.71f, 1.71f, 0f, false, true, 3.06f, 0f)
                lineToRelative(1.78f, 3.54f)
                arcTo(1.73f, 1.73f, 0f, false, true, 5.78f, 7.5f)
                horizontalLineTo(2.22f)
                arcTo(1.73f, 1.73f, 0f, false, true, 0.7f, 4.99f)
                lineToRelative(1.78f, -3.54f)
                close()
                moveTo(9f, 2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 5.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(2.5f, 6.33f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0f)
                lineToRelative(1.98f, 1.15f)
                curveToRelative(0.31f, 0.18f, 0.5f, 0.5f, 0.5f, 0.87f)
                verticalLineToRelative(2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.5f, 0.86f)
                lineToRelative(-1.98f, 1.15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0f)
                lineTo(9.5f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, -0.5f, -0.87f)
                verticalLineToRelative(-2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.5f, -0.86f)
                lineToRelative(2f, -1.15f)
                close()
                moveTo(1f, 12f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
        }.build()
        return _Diversity16!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity16: ImageVector? = null
