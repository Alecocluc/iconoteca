package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RowChild16: ImageVector
    get() {
        if (_RowChild16 != null) {
            return _RowChild16!!
        }
        _RowChild16 = ImageVector.Builder(
            name = "RowChild16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.75f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.5f)
                curveTo(14f, 6.22f, 13.22f, 7f, 12.25f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.25f)
                curveTo(8f, 9.78f, 8.78f, 9f, 9.75f, 9f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-2.5f)
                curveTo(8.78f, 14f, 8f, 13.22f, 8f, 12.25f)
                verticalLineTo(12f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 9.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.25f)
                curveTo(2.78f, 7f, 2f, 6.22f, 2f, 5.25f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(7f, 8.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(12.25f, 6f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _RowChild16!!
    }

@Suppress("ObjectPropertyName")
private var _RowChild16: ImageVector? = null
