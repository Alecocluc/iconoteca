package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleInclude24: ImageVector
    get() {
        if (_TableSimpleInclude24 != null) {
            return _TableSimpleInclude24!!
        }
        _TableSimpleInclude24 = ImageVector.Builder(
            name = "TableSimpleInclude24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.17f)
                curveToRelative(-0.39f, -0.46f, -0.9f, -0.82f, -1.5f, -1.01f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5.84f)
                curveToRelative(-0.57f, 0.13f, -1.09f, 0.42f, -1.5f, 0.81f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6.65f)
                curveToRelative(-0.39f, 0.41f, -0.68f, 0.93f, -0.81f, 1.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(4.16f)
                curveToRelative(0.19f, 0.6f, 0.55f, 1.11f, 1.01f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(8.25f, 7.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _TableSimpleInclude24!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude24: ImageVector? = null
