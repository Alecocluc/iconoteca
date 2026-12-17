package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableStackRight28: ImageVector
    get() {
        if (_TableStackRight28 != null) {
            return _TableStackRight28!!
        }
        _TableStackRight28 = ImageVector.Builder(
            name = "TableStackRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 21.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(17.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                close()
                moveTo(17f, 9.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                close()
                moveTo(11f, 11f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                close()
                moveTo(9.5f, 9.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-5f, 1.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(0f, 10.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                close()
                moveTo(11f, 23.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(25f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
            }
        }.build()
        return _TableStackRight28!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackRight28: ImageVector? = null
