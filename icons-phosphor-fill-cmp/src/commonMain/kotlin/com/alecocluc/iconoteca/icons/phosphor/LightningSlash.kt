package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LightningSlash: ImageVector
    get() {
        if (_LightningSlash != null) {
            return _LightningSlash!!
        }
        _LightningSlash = ImageVector.Builder(
            name = "LightningSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineToRelative(-38.37f, -42.2f)
                lineToRelative(-61.86f, 66.28f)
                arcToRelative(8f, 8f, 0f, false, true, -13.69f, -7f)
                lineToRelative(14.66f, -73.33f)
                lineTo(45.19f, 143.49f)
                arcToRelative(8f, 8f, 0f, false, true, -3f, -13f)
                lineToRelative(39.18f, -42f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveToRelative(-34.14f, -61.34f)
                arcToRelative(8f, 8f, 0f, false, false, 5.86f, 2.62f)
                horizontalLineToRelative(0.06f)
                arcToRelative(8f, 8f, 0f, false, false, 5.85f, -2.55f)
                lineToRelative(22.3f, -23.89f)
                arcToRelative(8f, 8f, 0f, false, false, -3f, -12.95f)
                lineTo(153.18f, 90.9f)
                lineToRelative(14.66f, -73.33f)
                arcToRelative(8f, 8f, 0f, false, false, -13.69f, -7f)
                lineTo(108.27f, 59.7f)
                arcToRelative(8f, 8f, 0f, false, false, -0.07f, 10.84f)
                close()
            }
        }.build()
        return _LightningSlash!!
    }

@Suppress("ObjectPropertyName")
private var _LightningSlash: ImageVector? = null
