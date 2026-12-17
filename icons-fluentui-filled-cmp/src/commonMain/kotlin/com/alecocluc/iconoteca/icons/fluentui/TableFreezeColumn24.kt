package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeColumn24: ImageVector
    get() {
        if (_TableFreezeColumn24 != null) {
            return _TableFreezeColumn24!!
        }
        _TableFreezeColumn24 = ImageVector.Builder(
            name = "TableFreezeColumn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 21f)
                horizontalLineToRelative(1.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0f, -6.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-1.5f, -5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(4.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(9.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(8.25f)
                verticalLineToRelative(5f)
                close()
                moveTo(16f, 8f)
                horizontalLineToRelative(5f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _TableFreezeColumn24!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumn24: ImageVector? = null
