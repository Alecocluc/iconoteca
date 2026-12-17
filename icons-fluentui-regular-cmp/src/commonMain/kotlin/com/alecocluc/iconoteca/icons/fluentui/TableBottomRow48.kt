package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableBottomRow48: ImageVector
    get() {
        if (_TableBottomRow48 != null) {
            return _TableBottomRow48!!
        }
        _TableBottomRow48 = ImageVector.Builder(
            name = "TableBottomRow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42f, 12.25f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 28.5f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(28.5f)
                horizontalLineToRelative(-31f)
                close()
                moveToRelative(0f, 7.25f)
                verticalLineTo(31f)
                horizontalLineTo(17f)
                verticalLineToRelative(8.5f)
                horizontalLineToRelative(-4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                close()
                moveToRelative(20f, 3.75f)
                horizontalLineToRelative(-9f)
                verticalLineTo(31f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(7.25f, 0f)
                horizontalLineTo(31f)
                verticalLineTo(31f)
                horizontalLineToRelative(8.5f)
                verticalLineToRelative(4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                close()
            }
        }.build()
        return _TableBottomRow48!!
    }

@Suppress("ObjectPropertyName")
private var _TableBottomRow48: ImageVector? = null
