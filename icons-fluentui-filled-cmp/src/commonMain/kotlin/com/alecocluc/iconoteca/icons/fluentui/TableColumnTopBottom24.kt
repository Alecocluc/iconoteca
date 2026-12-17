package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableColumnTopBottom24: ImageVector
    get() {
        if (_TableColumnTopBottom24 != null) {
            return _TableColumnTopBottom24!!
        }
        _TableColumnTopBottom24 = ImageVector.Builder(
            name = "TableColumnTopBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 21f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(21f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(1.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(5f, -6.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveTo(21f, 8f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-6.5f, -5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 16f)
                verticalLineToRelative(1.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(11.5f, -6.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _TableColumnTopBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _TableColumnTopBottom24: ImageVector? = null
