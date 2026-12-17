package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimple16: ImageVector
    get() {
        if (_TableSimple16 != null) {
            return _TableSimple16!!
        }
        _TableSimple16 = ImageVector.Builder(
            name = "TableSimple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                close()
                moveToRelative(1f, 4f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(4.5f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-3f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(1f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(4.5f, -1f)
                horizontalLineTo(8.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _TableSimple16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple16: ImageVector? = null
