package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableInsertRow28: ImageVector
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
                horizontalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 16.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.25f, 9f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 11.75f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(2.75f, 1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(10f)
                verticalLineToRelative(7f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(5.75f, 0f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(6.5f, 0f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _TableInsertRow28!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertRow28: ImageVector? = null
