package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShiftsOpen24: ImageVector
    get() {
        if (_ShiftsOpen24 != null) {
            return _ShiftsOpen24!!
        }
        _ShiftsOpen24 = ImageVector.Builder(
            name = "ShiftsOpen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-11f)
                arcTo(3.5f, 3.5f, 0f, false, false, 17.5f, 3f)
                horizontalLineTo(15f)
                close()
                moveTo(5f, 6.5f)
                curveTo(5f, 5.67f, 5.67f, 5f, 6.5f, 5f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 6.5f)
                verticalLineToRelative(11f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 21f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(7.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _ShiftsOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsOpen24: ImageVector? = null
