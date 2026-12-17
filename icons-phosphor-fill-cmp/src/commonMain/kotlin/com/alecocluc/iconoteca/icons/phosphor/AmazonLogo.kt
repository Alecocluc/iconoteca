package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AmazonLogo: ImageVector
    get() {
        if (_AmazonLogo != null) {
            return _AmazonLogo!!
        }
        _AmazonLogo = ImageVector.Builder(
            name = "AmazonLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 136f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 136f)
                close()
                moveToRelative(80f, -8f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-80f, -24f)
                verticalLineToRelative(0f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 64f)
                verticalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(104f)
                arcTo(40f, 40f, 0f, false, false, 94.13f, 82.71f)
                arcToRelative(8f, 8f, 0f, false, false, 13.54f, 8.52f)
                arcTo(24f, 24f, 0f, false, true, 152f, 104f)
                close()
                moveToRelative(44.81f, 65.61f)
                arcToRelative(8f, 8f, 0f, false, false, -11.2f, 1.58f)
                arcToRelative(72f, 72f, 0f, false, true, -115.22f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -12.78f, 9.62f)
                arcToRelative(88f, 88f, 0f, false, false, 140.78f, 0f)
                arcTo(8f, 8f, 0f, false, false, 196.81f, 169.61f)
                close()
            }
        }.build()
        return _AmazonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AmazonLogo: ImageVector? = null
