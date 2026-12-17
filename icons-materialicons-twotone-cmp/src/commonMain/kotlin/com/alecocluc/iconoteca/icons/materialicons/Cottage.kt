package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Cottage: ImageVector
    get() {
        if (_Cottage != null) {
            return _Cottage!!
        }
        _Cottage = ImageVector.Builder(
            name = "Cottage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18f, 19f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(-8.9f)
                lineToRelative(6f, -4.58f)
                lineToRelative(6f, 4.58f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                lineTo(6f, 7.58f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(3.11f)
                lineTo(1f, 11.4f)
                lineToRelative(1.21f, 1.59f)
                lineTo(4f, 11.62f)
                verticalLineTo(21f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-9.38f)
                lineToRelative(1.79f, 1.36f)
                lineTo(23f, 11.4f)
                lineTo(12f, 3f)
                close()
                moveToRelative(6f, 16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(-8.9f)
                lineToRelative(6f, -4.58f)
                lineToRelative(6f, 4.58f)
                verticalLineTo(19f)
                close()
                moveTo(10f, 1f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                horizontalLineTo(4f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _Cottage!!
    }

@Suppress("ObjectPropertyName")
private var _Cottage: ImageVector? = null
