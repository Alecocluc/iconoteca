package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVertical24: ImageVector
    get() {
        if (_DataBarVertical24 != null) {
            return _DataBarVertical24!!
        }
        _DataBarVertical24 = ImageVector.Builder(
            name = "DataBarVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                curveTo(6.99f, 3f, 8f, 4f, 8f, 5.25f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                verticalLineTo(5.25f)
                curveTo(3.5f, 4f, 4.5f, 3f, 5.75f, 3f)
                close()
                moveToRelative(6.5f, 4f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveTo(10f, 8f, 11f, 7f, 12.25f, 7f)
                close()
                moveToRelative(6.5f, 4f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                close()
                moveToRelative(-13f, -6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(6.5f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(6.5f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _DataBarVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVertical24: ImageVector? = null
