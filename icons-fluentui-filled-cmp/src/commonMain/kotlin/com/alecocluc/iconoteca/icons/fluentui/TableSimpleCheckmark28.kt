package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleCheckmark28: ImageVector
    get() {
        if (_TableSimpleCheckmark28 != null) {
            return _TableSimpleCheckmark28!!
        }
        _TableSimpleCheckmark28 = ImageVector.Builder(
            name = "TableSimpleCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(10.25f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                close()
                moveTo(3f, 14.75f)
                horizontalLineToRelative(10.25f)
                verticalLineTo(25f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(11.75f, 0f)
                verticalLineTo(25f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(14.75f)
                close()
                moveToRelative(0f, -11.75f)
                verticalLineToRelative(10.25f)
                horizontalLineTo(25f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(8.03f, 15.78f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.97f, 0.97f)
                lineToRelative(2.47f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark28: ImageVector? = null
