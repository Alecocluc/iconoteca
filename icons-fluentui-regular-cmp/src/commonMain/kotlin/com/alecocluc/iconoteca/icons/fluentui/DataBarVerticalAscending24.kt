package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalAscending24: ImageVector
    get() {
        if (_DataBarVerticalAscending24 != null) {
            return _DataBarVerticalAscending24!!
        }
        _DataBarVerticalAscending24 = ImageVector.Builder(
            name = "DataBarVerticalAscending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                curveTo(17.01f, 3f, 16f, 4f, 16f, 5.25f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                verticalLineTo(5.25f)
                curveTo(20.5f, 4f, 19.5f, 3f, 18.25f, 3f)
                close()
                moveToRelative(-6.5f, 4f)
                curveTo(10.51f, 7f, 9.5f, 8f, 9.5f, 9.25f)
                verticalLineToRelative(9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveTo(14f, 8f, 13f, 7f, 11.75f, 7f)
                close()
                moveToRelative(-6.5f, 4f)
                curveTo(4.01f, 11f, 3f, 12f, 3f, 13.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveTo(7.5f, 12f, 6.5f, 11f, 5.25f, 11f)
                close()
                moveToRelative(13f, -6.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-6.5f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-6.5f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _DataBarVerticalAscending24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAscending24: ImageVector? = null
