package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleExclude16: ImageVector
    get() {
        if (_TableSimpleExclude16 != null) {
            return _TableSimpleExclude16!!
        }
        _TableSimpleExclude16 = ImageVector.Builder(
            name = "TableSimpleExclude16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(5f)
                horizontalLineTo(1f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                close()
                moveTo(1f, 9.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                close()
                moveTo(12f, 6f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-1.75f, 2.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TableSimpleExclude16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleExclude16: ImageVector? = null
