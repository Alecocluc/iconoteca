package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveBelow28: ImageVector
    get() {
        if (_TableMoveBelow28 != null) {
            return _TableMoveBelow28!!
        }
        _TableMoveBelow28 = ImageVector.Builder(
            name = "TableMoveBelow28",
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
                moveTo(25f, 11f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(25f)
                close()
                moveToRelative(0f, -4.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                close()
                moveTo(11f, 3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6.5f)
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
                moveTo(4f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                close()
                moveToRelative(13f, -6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-1f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(-4.75f, 7.69f)
                lineToRelative(1f, 0.89f)
                verticalLineTo(16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.58f)
                lineToRelative(1f, -0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 1.13f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, 0f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -1.12f)
                close()
            }
        }.build()
        return _TableMoveBelow28!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveBelow28: ImageVector? = null
