package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackAbove28: ImageVector
    get() {
        if (_TableStackAbove28 != null) {
            return _TableStackAbove28!!
        }
        _TableStackAbove28 = ImageVector.Builder(
            name = "TableStackAbove28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(20.5f)
                close()
                moveTo(3f, 17f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 4.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                close()
                moveTo(17f, 25f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(25f)
                close()
                moveToRelative(4.25f, 0f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                close()
                moveTo(24f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-13f, 6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableStackAbove28!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackAbove28: ImageVector? = null
