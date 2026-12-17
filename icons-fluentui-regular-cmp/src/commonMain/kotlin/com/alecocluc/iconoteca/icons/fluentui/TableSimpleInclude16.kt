package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleInclude16: ImageVector
    get() {
        if (_TableSimpleInclude16 != null) {
            return _TableSimpleInclude16!!
        }
        _TableSimpleInclude16 = ImageVector.Builder(
            name = "TableSimpleInclude16",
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
                horizontalLineToRelative(2.76f)
                arcToRelative(3f, 3f, 0f, false, true, -0.59f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3.67f)
                arcToRelative(3f, 3f, 0f, false, true, 0.6f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-3f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4.26f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, -0.59f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.17f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.6f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                close()
                moveToRelative(5.5f, 4.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TableSimpleInclude16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude16: ImageVector? = null
