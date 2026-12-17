package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalAdd24: ImageVector
    get() {
        if (_DataBarVerticalAdd24 != null) {
            return _DataBarVerticalAdd24!!
        }
        _DataBarVerticalAdd24 = ImageVector.Builder(
            name = "DataBarVerticalAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                curveTo(17f, 3f, 16f, 4f, 16f, 5.25f)
                verticalLineToRelative(5.92f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 4.5f, 0.56f)
                verticalLineTo(5.25f)
                curveTo(20.5f, 4f, 19.5f, 3f, 18.25f, 3f)
                close()
                moveTo(14f, 9.25f)
                verticalLineToRelative(2.77f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12f, 20.98f)
                lineToRelative(-0.26f, 0.02f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                close()
                moveToRelative(-11f, 4f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(20f, 4.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _DataBarVerticalAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAdd24: ImageVector? = null
