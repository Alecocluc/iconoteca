package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleInclude16: ImageVector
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
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5.26f)
                lineToRelative(0.24f, -0.24f)
                verticalLineTo(2f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(2f, 8.5f)
                horizontalLineToRelative(4.67f)
                arcToRelative(3f, 3f, 0f, false, false, -0.17f, 1f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.77f, 0.29f, 1.47f, 0.76f, 2f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(12f, -4f)
                verticalLineToRelative(2.76f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -2f, -0.76f)
                horizontalLineTo(9.5f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, 0.17f)
                verticalLineTo(2f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                close()
                moveTo(7.5f, 9.25f)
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
