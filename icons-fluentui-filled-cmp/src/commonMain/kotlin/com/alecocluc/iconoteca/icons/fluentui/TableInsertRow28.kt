package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableInsertRow28: ImageVector
    get() {
        if (_TableInsertRow28 != null) {
            return _TableInsertRow28!!
        }
        _TableInsertRow28 = ImageVector.Builder(
            name = "TableInsertRow28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 23.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(0f, -20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveTo(3f, 16.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 19f)
                horizontalLineTo(9.5f)
                verticalLineTo(9f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 11.75f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(17f, 19f)
                horizontalLineToRelative(-6f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 11.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.25f, 19f)
                horizontalLineTo(18.5f)
                close()
            }
        }.build()
        return _TableInsertRow28!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertRow28: ImageVector? = null
