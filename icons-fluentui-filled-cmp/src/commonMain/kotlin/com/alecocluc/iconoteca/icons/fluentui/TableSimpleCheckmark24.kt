package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleCheckmark24: ImageVector
    get() {
        if (_TableSimpleCheckmark24 != null) {
            return _TableSimpleCheckmark24!!
        }
        _TableSimpleCheckmark24 = ImageVector.Builder(
            name = "TableSimpleCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 12.75f)
                verticalLineTo(21f)
                horizontalLineToRelative(-5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(8.25f)
                close()
                moveToRelative(1.5f, 8.25f)
                verticalLineToRelative(-8.25f)
                horizontalLineTo(21f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, -18f)
                verticalLineToRelative(8.25f)
                horizontalLineTo(21f)
                verticalLineToRelative(-5f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-1.5f, 0f)
                verticalLineToRelative(8.25f)
                horizontalLineTo(3f)
                verticalLineToRelative(-5f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(7.53f, 13.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.47f, 1.47f)
                lineToRelative(-0.47f, -0.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1f, 1f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark24: ImageVector? = null
