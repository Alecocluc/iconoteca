package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMultiple32: ImageVector
    get() {
        if (_TableMultiple32 != null) {
            return _TableMultiple32!!
        }
        _TableMultiple32 = ImageVector.Builder(
            name = "TableMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.5f, 7.25f)
                curveToRelative(1.2f, 0.81f, 2f, 2.19f, 2f, 3.75f)
                verticalLineToRelative(9.5f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.75f, -2f)
                horizontalLineTo(20.5f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(7.25f)
                close()
                moveTo(9f, 25f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 20.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(9f, 17f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveTo(9f, 9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineTo(9f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(3.5f, -6f)
                arcTo(4.5f, 4.5f, 0f, false, true, 25f, 7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-6f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _TableMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _TableMultiple32: ImageVector? = null
