package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShoppingBagOpen: ImageVector
    get() {
        if (_ShoppingBagOpen != null) {
            return _ShoppingBagOpen!!
        }
        _ShoppingBagOpen = ImageVector.Builder(
            name = "ShoppingBagOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(76f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                close()
                moveTo(44f, 196f)
                verticalLineTo(100f)
                horizontalLineTo(212f)
                verticalLineToRelative(96f)
                close()
                moveToRelative(136f, -72f)
                arcToRelative(52f, 52f, 0f, false, true, -104f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagOpen!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagOpen: ImageVector? = null
