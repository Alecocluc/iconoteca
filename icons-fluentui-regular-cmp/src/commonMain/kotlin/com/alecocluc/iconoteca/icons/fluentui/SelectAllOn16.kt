package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SelectAllOn16: ImageVector
    get() {
        if (_SelectAllOn16 != null) {
            return _SelectAllOn16!!
        }
        _SelectAllOn16 = ImageVector.Builder(
            name = "SelectAllOn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.85f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(6.5f, 7.79f)
                lineTo(5.35f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                close()
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(7f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13f, 9.5f)
                verticalLineTo(4f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _SelectAllOn16!!
    }

@Suppress("ObjectPropertyName")
private var _SelectAllOn16: ImageVector? = null
