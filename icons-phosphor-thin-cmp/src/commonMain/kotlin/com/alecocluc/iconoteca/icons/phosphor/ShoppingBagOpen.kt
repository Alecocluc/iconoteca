package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShoppingBagOpen: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(76f)
                horizontalLineTo(36f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
                moveTo(216f, 204f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(84f)
                horizontalLineTo(220f)
                verticalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 216f, 204f)
                close()
                moveToRelative(-44f, -92f)
                arcToRelative(44f, 44f, 0f, false, true, -88f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagOpen!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagOpen: ImageVector? = null
