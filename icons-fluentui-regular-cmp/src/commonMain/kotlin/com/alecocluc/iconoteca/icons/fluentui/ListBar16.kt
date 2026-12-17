package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ListBar16: ImageVector
    get() {
        if (_ListBar16 != null) {
            return _ListBar16!!
        }
        _ListBar16 = ImageVector.Builder(
            name = "ListBar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 2f)
                curveTo(2.78f, 2f, 2f, 2.78f, 2f, 3.75f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.49f, 0.2f, 0.93f, 0.53f, 1.25f)
                curveToRelative(-0.33f, 0.32f, -0.53f, 0.76f, -0.53f, 1.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.49f, 0.2f, 0.93f, 0.53f, 1.25f)
                curveToRelative(-0.33f, 0.32f, -0.53f, 0.76f, -0.53f, 1.25f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.49f, -0.2f, -0.93f, -0.53f, -1.25f)
                curveToRelative(0.33f, -0.32f, 0.53f, -0.76f, 0.53f, -1.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.49f, -0.2f, -0.93f, -0.53f, -1.25f)
                curveToRelative(0.33f, -0.32f, 0.53f, -0.76f, 0.53f, -1.25f)
                verticalLineToRelative(-1f)
                curveTo(14f, 2.78f, 13.22f, 2f, 12.25f, 2f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(3f, 11.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(5f)
                verticalLineTo(13f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1f)
                close()
                moveTo(6f, 13f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, -3.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, -4f)
                verticalLineTo(3f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 3f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 4.75f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, 3.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 8.75f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ListBar16!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar16: ImageVector? = null
