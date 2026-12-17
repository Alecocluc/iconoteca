package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveAbove28: ImageVector
    get() {
        if (_TableMoveAbove28 != null) {
            return _TableMoveAbove28!!
        }
        _TableMoveAbove28 = ImageVector.Builder(
            name = "TableMoveAbove28",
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
                horizontalLineToRelative(-1.25f)
                verticalLineToRelative(1f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(4.75f, -7.69f)
                lineToRelative(-1f, -0.89f)
                verticalLineTo(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(8.42f)
                lineToRelative(-1f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, -1.13f)
                lineToRelative(2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0f)
                lineToRelative(2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, 1.12f)
                close()
            }
        }.build()
        return _TableMoveAbove28!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveAbove28: ImageVector? = null
