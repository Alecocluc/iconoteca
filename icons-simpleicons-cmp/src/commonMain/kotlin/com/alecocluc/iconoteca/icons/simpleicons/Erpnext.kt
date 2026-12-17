package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Erpnext: ImageVector
    get() {
        if (_Erpnext != null) {
            return _Erpnext!!
        }
        _Erpnext = ImageVector.Builder(
            name = "Erpnext",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.88f, 0f)
                curveTo(1.29f, 0f, 0f, 1.29f, 0f, 2.88f)
                verticalLineToRelative(18.24f)
                curveTo(0f, 22.71f, 1.29f, 24f, 2.88f, 24f)
                horizontalLineToRelative(18.24f)
                curveToRelative(1.59f, 0f, 2.88f, -1.29f, 2.88f, -2.88f)
                verticalLineTo(2.88f)
                curveTo(24f, 1.29f, 22.71f, 0f, 21.12f, 0f)
                close()
                moveToRelative(5.04f, 5.76f)
                horizontalLineToRelative(8.254f)
                verticalLineToRelative(2.146f)
                horizontalLineTo(7.92f)
                close()
                moveToRelative(0f, 5.033f)
                horizontalLineToRelative(7.85f)
                verticalLineToRelative(2.146f)
                horizontalLineToRelative(-5.233f)
                verticalLineToRelative(2.954f)
                horizontalLineToRelative(5.703f)
                verticalLineToRelative(2.146f)
                horizontalLineTo(7.92f)
                close()
            }
        }.build()
        return _Erpnext!!
    }

@Suppress("ObjectPropertyName")
private var _Erpnext: ImageVector? = null
