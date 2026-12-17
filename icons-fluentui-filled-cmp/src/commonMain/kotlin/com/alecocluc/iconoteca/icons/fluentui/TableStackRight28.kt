package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackRight28: ImageVector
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
                moveTo(23.5f, 24.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                close()
                moveTo(11f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(-6f)
                verticalLineTo(3f)
                close()
                moveTo(6.75f, 3f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                close()
                moveTo(3f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6.5f)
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
                moveTo(17f, 24f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(24f)
                close()
                moveToRelative(-6f, -13f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _TableStackRight28!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackRight28: ImageVector? = null
