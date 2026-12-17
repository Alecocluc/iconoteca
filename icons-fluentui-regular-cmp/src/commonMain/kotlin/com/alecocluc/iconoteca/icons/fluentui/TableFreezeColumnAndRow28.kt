package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableFreezeColumnAndRow28: ImageVector
    get() {
        if (_TableFreezeColumnAndRow28 != null) {
            return _TableFreezeColumnAndRow28!!
        }
        _TableFreezeColumnAndRow28 = ImageVector.Builder(
            name = "TableFreezeColumnAndRow28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(6.75f, 23.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-14f)
                horizontalLineToRelative(14f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                close()
                moveTo(17f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(6.5f, -6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(11f, 18.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(7.5f, 5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _TableFreezeColumnAndRow28!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumnAndRow28: ImageVector? = null
