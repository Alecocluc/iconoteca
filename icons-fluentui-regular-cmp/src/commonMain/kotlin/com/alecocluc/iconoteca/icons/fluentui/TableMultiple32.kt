package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMultiple32: ImageVector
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
                moveTo(20.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 25f, 7.5f)
                verticalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 20.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(13f)
                close()
                moveTo(5f, 18f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 23f)
                horizontalLineTo(10f)
                verticalLineToRelative(-5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(6f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(5f, 12f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(6f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(5f)
                verticalLineTo(5f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(4.5f, 5f)
                horizontalLineToRelative(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(5f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20.5f, 5f)
                horizontalLineTo(18f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _TableMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _TableMultiple32: ImageVector? = null
