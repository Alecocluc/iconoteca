package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vault: ImageVector
    get() {
        if (_Vault != null) {
            return _Vault!!
        }
        _Vault = ImageVector.Builder(
            name = "Vault",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                lineToRelative(11.955f, 24f)
                lineTo(24f, 0f)
                close()
                moveToRelative(13.366f, 4.827f)
                horizontalLineToRelative(1.393f)
                verticalLineToRelative(1.38f)
                horizontalLineToRelative(-1.393f)
                close()
                moveToRelative(-2.77f, 5.569f)
                horizontalLineTo(9.22f)
                verticalLineTo(8.993f)
                horizontalLineToRelative(1.389f)
                close()
                moveToRelative(0f, -2.087f)
                horizontalLineTo(9.22f)
                verticalLineTo(6.906f)
                horizontalLineToRelative(1.389f)
                close()
                moveToRelative(0f, -2.086f)
                horizontalLineTo(9.22f)
                verticalLineTo(4.819f)
                horizontalLineToRelative(1.389f)
                close()
                moveToRelative(2.087f, 6.263f)
                horizontalLineToRelative(-1.377f)
                verticalLineTo(11.08f)
                horizontalLineToRelative(1.388f)
                close()
                moveToRelative(0f, -2.09f)
                horizontalLineToRelative(-1.377f)
                verticalLineTo(8.993f)
                horizontalLineToRelative(1.388f)
                close()
                moveToRelative(0f, -2.087f)
                horizontalLineToRelative(-1.377f)
                verticalLineTo(6.906f)
                horizontalLineToRelative(1.388f)
                close()
                moveToRelative(0f, -2.086f)
                horizontalLineToRelative(-1.377f)
                verticalLineTo(4.819f)
                horizontalLineToRelative(1.388f)
                close()
                moveToRelative(0.683f, 0.683f)
                horizontalLineToRelative(1.393f)
                verticalLineToRelative(1.389f)
                horizontalLineToRelative(-1.393f)
                close()
                moveToRelative(0f, 3.475f)
                verticalLineTo(8.993f)
                horizontalLineToRelative(1.389f)
                verticalLineToRelative(1.388f)
                close()
            }
        }.build()
        return _Vault!!
    }

@Suppress("ObjectPropertyName")
private var _Vault: ImageVector? = null
