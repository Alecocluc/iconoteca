package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShoppingBagOpen: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(80f)
                horizontalLineTo(32f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(72f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(216f)
                verticalLineTo(200f)
                close()
                moveToRelative(-40f, -88f)
                arcToRelative(48f, 48f, 0f, false, true, -96f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagOpen!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagOpen: ImageVector? = null
