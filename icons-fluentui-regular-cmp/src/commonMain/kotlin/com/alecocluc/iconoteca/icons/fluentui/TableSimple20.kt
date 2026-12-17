package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimple20: ImageVector
    get() {
        if (_TableSimple20 != null) {
            return _TableSimple20!!
        }
        _TableSimple20 = ImageVector.Builder(
            name = "TableSimple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(1f, 5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5.5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5.5f, -1f)
                verticalLineTo(4f)
                horizontalLineToRelative(-4f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(5.5f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(16f)
                close()
            }
        }.build()
        return _TableSimple20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple20: ImageVector? = null
