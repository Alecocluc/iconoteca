package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tabs16: ImageVector
    get() {
        if (_Tabs16 != null) {
            return _Tabs16!!
        }
        _Tabs16 = ImageVector.Builder(
            name = "Tabs16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1f, -2f)
                verticalLineToRelative(-3f)
                arcTo(5.5f, 5.5f, 0f, false, true, 6.5f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.82f, 0f, 1.54f, 0.4f, 2f, 1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(4.06f, 6.4f)
                arcTo(3f, 3f, 0f, false, true, 7f, 4f)
                horizontalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, -1f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.82f, 0.4f, 1.54f, 1f, 2f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.2f, 0.02f, -0.4f, 0.06f, -0.6f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 7.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 12.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(7.5f, 6f)
                curveTo(6.67f, 6f, 6f, 6.67f, 6f, 7.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Tabs16!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs16: ImageVector? = null
