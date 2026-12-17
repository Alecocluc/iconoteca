package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleInclude32: ImageVector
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
                moveTo(15f, 14.79f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, -0.21f, 0.21f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineTo(15f)
                verticalLineToRelative(11.79f)
                close()
                moveTo(3f, 17f)
                horizontalLineToRelative(10.67f)
                curveToRelative(-0.11f, 0.4f, -0.17f, 0.82f, -0.17f, 1.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.26f, 0.49f, 2.4f, 1.29f, 3.25f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(17f)
                close()
                moveToRelative(26f, -9.5f)
                verticalLineToRelative(7.29f)
                curveToRelative(-0.85f, -0.8f, -2f, -1.29f, -3.25f, -1.29f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.43f, 0f, -0.85f, 0.06f, -1.25f, 0.17f)
                verticalLineTo(3f)
                horizontalLineToRelative(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                close()
                moveTo(15f, 18.25f)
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
