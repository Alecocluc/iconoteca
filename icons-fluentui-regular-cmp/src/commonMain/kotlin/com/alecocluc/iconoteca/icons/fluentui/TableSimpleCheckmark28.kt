package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleCheckmark28: ImageVector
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
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(8.75f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(10.25f, 6.5f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(-8.75f)
                close()
                moveTo(4.5f, 14.75f)
                horizontalLineToRelative(8.75f)
                verticalLineToRelative(8.75f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(17.28f, 2.47f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.97f, 0.97f)
                lineToRelative(2.47f, -2.47f)
                curveToRelative(0.29f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark28: ImageVector? = null
