package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.Basket3: ImageVector
    get() {
        if (_Basket3 != null) {
            return _Basket3!!
        }
        _Basket3 = ImageVector.Builder(
            name = "Basket3",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.757f, 1.071f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.172f, 0.686f)
                lineTo(3.383f, 6f)
                horizontalLineToRelative(9.234f)
                lineTo(10.07f, 1.757f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.858f, -0.514f)
                lineTo(13.783f, 6f)
                horizontalLineTo(15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1f)
                arcTo(0.5f, 0.5f, 0f, false, true, 0.5f, 6f)
                horizontalLineToRelative(1.717f)
                lineTo(5.07f, 1.243f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.686f, -0.172f)
                close()
                moveTo(3.394f, 15f)
                lineToRelative(-1.48f, -6f)
                horizontalLineToRelative(-0.97f)
                lineToRelative(1.525f, 6.426f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.729f, 0.574f)
                horizontalLineToRelative(9.606f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.73f, -0.574f)
                lineTo(15.056f, 9f)
                horizontalLineToRelative(-0.972f)
                lineToRelative(-1.479f, 6f)
                close()
            }
        }.build()
        return _Basket3!!
    }

@Suppress("ObjectPropertyName")
private var _Basket3: ImageVector? = null
