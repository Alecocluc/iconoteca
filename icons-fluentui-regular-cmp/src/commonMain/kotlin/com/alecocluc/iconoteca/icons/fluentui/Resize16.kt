package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Resize16: ImageVector
    get() {
        if (_Resize16 != null) {
            return _Resize16!!
        }
        _Resize16 = ImageVector.Builder(
            name = "Resize16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                horizontalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-2f, 11f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveTo(9f, 7.67f, 8.33f, 7f, 7.5f, 7f)
                horizontalLineToRelative(-3f)
                curveTo(3.67f, 7f, 3f, 7.67f, 3f, 8.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 6f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 8.5f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 14f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveTo(14f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Resize16!!
    }

@Suppress("ObjectPropertyName")
private var _Resize16: ImageVector? = null
