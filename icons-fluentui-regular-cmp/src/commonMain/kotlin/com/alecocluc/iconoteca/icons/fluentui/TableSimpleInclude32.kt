package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleInclude32: ImageVector
    get() {
        if (_TableSimpleInclude32 != null) {
            return _TableSimpleInclude32!!
        }
        _TableSimpleInclude32 = ImageVector.Builder(
            name = "TableSimpleInclude32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(7.29f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, -2f, -1.12f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineTo(17f)
                verticalLineToRelative(8.67f)
                curveToRelative(-0.76f, 0.2f, -1.44f, 0.6f, -2f, 1.12f)
                verticalLineTo(5f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(9.79f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, -1.12f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(6.17f)
                curveToRelative(0.2f, 0.76f, 0.6f, 1.44f, 1.12f, 2f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveToRelative(12f, 10.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 15f, 25.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _TableSimpleInclude32!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude32: ImageVector? = null
