package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PhoneSlash: ImageVector
    get() {
        if (_PhoneSlash != null) {
            return _PhoneSlash!!
        }
        _PhoneSlash = ImageVector.Builder(
            name = "PhoneSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.91f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineToRelative(-90.51f, -99.57f)
                arcToRelative(75.89f, 75.89f, 0f, false, false, -8.56f, 2.4f)
                lineToRelative(-5.9f, 29.51f)
                arcToRelative(16f, 16f, 0f, false, true, -9.75f, 11.72f)
                lineToRelative(-0.29f, 0.11f)
                lineToRelative(-49f, 17.37f)
                arcToRelative(16f, 16f, 0f, false, true, -18.38f, -5.07f)
                curveToRelative(-17.23f, -22.21f, -15.3f, -51.68f, 4.69f, -71.67f)
                arcTo(141.26f, 141.26f, 0f, false, true, 69.68f, 75.74f)
                lineTo(42.09f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.93f, 34.62f)
                close()
                moveToRelative(17.68f, -104.44f)
                curveToRelative(-28.86f, -28.87f, -69.5f, -44.16f, -111.49f, -42f)
                arcToRelative(8f, 8f, 0f, false, false, -5.5f, 13.37f)
                lineToRelative(90.81f, 99.9f)
                arcToRelative(8f, 8f, 0f, false, false, 3.24f, 2.16f)
                lineToRelative(9.25f, 3.28f)
                arcToRelative(16f, 16f, 0f, false, false, 18.38f, -5.07f)
                curveTo(253.51f, 155.64f, 251.58f, 126.17f, 231.59f, 106.18f)
                close()
            }
        }.build()
        return _PhoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSlash: ImageVector? = null
