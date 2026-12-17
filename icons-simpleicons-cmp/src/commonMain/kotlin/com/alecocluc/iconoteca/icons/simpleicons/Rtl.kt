package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rtl: ImageVector
    get() {
        if (_Rtl != null) {
            return _Rtl!!
        }
        _Rtl = ImageVector.Builder(
            name = "Rtl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 9.889f)
                verticalLineToRelative(4.222f)
                horizontalLineToRelative(7.498f)
                verticalLineTo(9.89f)
                horizontalLineTo(0f)
                close()
                moveToRelative(8.25f, 0f)
                verticalLineToRelative(4.222f)
                horizontalLineToRelative(7.5f)
                verticalLineTo(9.89f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(8.252f, 0f)
                verticalLineToRelative(4.222f)
                horizontalLineTo(24f)
                verticalLineTo(9.89f)
                horizontalLineToRelative(-7.498f)
                close()
                moveToRelative(-14.365f, 0.966f)
                horizontalLineTo(4.12f)
                curveToRelative(0.61f, 0f, 0.945f, 0.275f, 0.945f, 0.733f)
                curveToRelative(0f, 0.397f, -0.254f, 0.662f, -0.691f, 0.723f)
                lineToRelative(0.977f, 0.824f)
                horizontalLineToRelative(-0.754f)
                lineToRelative(-0.926f, -0.795f)
                horizontalLineTo(2.656f)
                verticalLineToRelative(0.795f)
                horizontalLineToRelative(-0.52f)
                verticalLineToRelative(-2.28f)
                close()
                moveToRelative(8.281f, 0f)
                horizontalLineToRelative(3.164f)
                verticalLineToRelative(0.448f)
                horizontalLineTo(12.26f)
                verticalLineToRelative(1.832f)
                horizontalLineToRelative(-0.52f)
                verticalLineToRelative(-1.832f)
                horizontalLineToRelative(-1.322f)
                verticalLineToRelative(-0.448f)
                close()
                moveToRelative(8.414f, 0f)
                horizontalLineToRelative(0.518f)
                verticalLineToRelative(1.832f)
                horizontalLineToRelative(2.32f)
                verticalLineToRelative(0.448f)
                horizontalLineToRelative(-2.838f)
                verticalLineToRelative(-2.28f)
                close()
                moveToRelative(-16.176f, 0.428f)
                verticalLineToRelative(0.631f)
                horizontalLineTo(4.06f)
                curveToRelative(0.325f, 0f, 0.478f, -0.103f, 0.478f, -0.316f)
                curveToRelative(0f, -0.214f, -0.153f, -0.315f, -0.478f, -0.315f)
                horizontalLineTo(2.656f)
                close()
            }
        }.build()
        return _Rtl!!
    }

@Suppress("ObjectPropertyName")
private var _Rtl: ImageVector? = null
