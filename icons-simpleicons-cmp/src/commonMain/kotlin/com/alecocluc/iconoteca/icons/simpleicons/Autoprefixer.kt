package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Autoprefixer: ImageVector
    get() {
        if (_Autoprefixer != null) {
            return _Autoprefixer!!
        }
        _Autoprefixer = ImageVector.Builder(
            name = "Autoprefixer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.87f, 21.045f)
                horizontalLineToRelative(2.923f)
                lineToRelative(0.959f, -3.068f)
                horizontalLineToRelative(4.503f)
                lineToRelative(0.949f, 3.068f)
                horizontalLineToRelative(2.922f)
                lineTo(11.94f, 2.955f)
                lineToRelative(-6.07f, 18.09f)
                close()
                moveToRelative(6.162f, -10.12f)
                lineToRelative(1.543f, 4.917f)
                horizontalLineToRelative(-3.153f)
                lineToRelative(1.553f, -4.916f)
                horizontalLineToRelative(0.057f)
                close()
                moveTo(24f, 17.617f)
                lineToRelative(-0.378f, -1.182f)
                lineToRelative(-6.266f, -0.59f)
                lineToRelative(0.733f, 2.127f)
                lineToRelative(5.91f, -0.354f)
                close()
                moveTo(6.644f, 15.843f)
                lineToRelative(-6.266f, 0.591f)
                lineTo(0f, 17.616f)
                lineToRelative(5.911f, 0.355f)
                lineToRelative(0.733f, -2.128f)
                close()
            }
        }.build()
        return _Autoprefixer!!
    }

@Suppress("ObjectPropertyName")
private var _Autoprefixer: ImageVector? = null
