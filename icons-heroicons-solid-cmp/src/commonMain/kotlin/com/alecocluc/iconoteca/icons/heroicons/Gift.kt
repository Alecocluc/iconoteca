package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Solid.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.375f, 3f)
                arcToRelative(1.875f, 1.875f, 0f, false, false, 0f, 3.75f)
                horizontalLineToRelative(1.875f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(3.375f)
                arcTo(1.875f, 1.875f, 0f, false, true, 1.5f, 9.375f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -1.036f, 0.84f, -1.875f, 1.875f, -1.875f)
                horizontalLineToRelative(3.193f)
                arcTo(3.375f, 3.375f, 0f, false, true, 12f, 2.753f)
                arcToRelative(3.375f, 3.375f, 0f, false, true, 5.432f, 3.997f)
                horizontalLineToRelative(3.943f)
                curveToRelative(1.035f, 0f, 1.875f, 0.84f, 1.875f, 1.875f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.036f, -0.84f, 1.875f, -1.875f, 1.875f)
                horizontalLineTo(12.75f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(1.875f)
                arcToRelative(1.875f, 1.875f, 0f, true, false, -1.875f, -1.875f)
                verticalLineTo(6.75f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(4.875f)
                curveTo(11.25f, 3.839f, 10.41f, 3f, 9.375f, 3f)
                close()
                moveTo(11.25f, 12.75f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.25f, 2.25f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-9f)
                close()
                moveTo(12.75f, 12.75f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(6.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.25f, -2.25f)
                verticalLineToRelative(-6.75f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
