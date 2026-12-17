package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableLock16: ImageVector
    get() {
        if (_TableLock16 != null) {
            return _TableLock16!!
        }
        _TableLock16 = ImageVector.Builder(
            name = "TableLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(1.84f)
                arcTo(3f, 3f, 0f, false, false, 9.26f, 6f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(5f, 11f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
                moveTo(5f, 3f)
                horizontalLineToRelative(-0.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                close()
                moveToRelative(8f, 2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                close()
                moveTo(9.5f, 8f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _TableLock16!!
    }

@Suppress("ObjectPropertyName")
private var _TableLock16: ImageVector? = null
