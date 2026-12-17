package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Storefront: ImageVector
    get() {
        if (_Storefront != null) {
            return _Storefront!!
        }
        _Storefront = ImageVector.Builder(
            name = "Storefront",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 96f)
                arcToRelative(6.19f, 6.19f, 0f, false, false, -0.22f, -1.65f)
                lineToRelative(-14.34f, -50.2f)
                arcTo(14.07f, 14.07f, 0f, false, false, 202f, 34f)
                horizontalLineTo(54f)
                arcTo(14.07f, 14.07f, 0f, false, false, 40.57f, 44.15f)
                lineTo(26.23f, 94.35f)
                arcTo(6.19f, 6.19f, 0f, false, false, 26f, 96f)
                verticalLineToRelative(16f)
                arcTo(38f, 38f, 0f, false, false, 42f, 143f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(143f)
                arcTo(38f, 38f, 0f, false, false, 230f, 112f)
                close()
                moveTo(52.11f, 47.45f)
                arcTo(2f, 2f, 0f, false, true, 54f, 46f)
                horizontalLineTo(202f)
                arcToRelative(2f, 2f, 0f, false, true, 1.92f, 1.45f)
                lineTo(216.05f, 90f)
                horizontalLineTo(40f)
                close()
                moveTo(102f, 102f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(10f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                close()
                moveToRelative(-64f, 0f)
                horizontalLineTo(90f)
                verticalLineToRelative(10f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                close()
                moveTo(202f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(148.66f)
                arcToRelative(38f, 38f, 0f, false, false, 42f, -16.21f)
                arcToRelative(37.95f, 37.95f, 0f, false, false, 64f, 0f)
                arcToRelative(38f, 38f, 0f, false, false, 42f, 16.21f)
                close()
                moveToRelative(-10f, -70f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, -26f)
                verticalLineTo(102f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(10f)
                arcTo(26f, 26f, 0f, false, true, 192f, 138f)
                close()
            }
        }.build()
        return _Storefront!!
    }

@Suppress("ObjectPropertyName")
private var _Storefront: ImageVector? = null
