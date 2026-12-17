package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Abstract: ImageVector
    get() {
        if (_Abstract != null) {
            return _Abstract!!
        }
        _Abstract = ImageVector.Builder(
            name = "Abstract",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(9.601f, 0f, 12f, 2.399f, 12f, 12f)
                curveToRelative(0f, 9.601f, -2.399f, 12f, -12f, 12f)
                curveToRelative(-9.601f, 0f, -12f, -2.399f, -12f, -12f)
                curveTo(0f, 2.399f, 2.399f, 0f, 12f, 0f)
                close()
                moveToRelative(-1.969f, 18.564f)
                curveToRelative(2.524f, 0.003f, 4.604f, -2.07f, 4.609f, -4.595f)
                curveToRelative(0f, -2.521f, -2.074f, -4.595f, -4.595f, -4.595f)
                reflectiveCurveTo(5.45f, 11.449f, 5.45f, 13.969f)
                curveToRelative(0f, 2.516f, 2.065f, 4.588f, 4.581f, 4.595f)
                close()
                moveToRelative(8.344f, -0.189f)
                verticalLineTo(5.625f)
                horizontalLineTo(5.625f)
                verticalLineToRelative(2.247f)
                horizontalLineToRelative(10.498f)
                verticalLineToRelative(10.503f)
                horizontalLineToRelative(2.252f)
                close()
                moveToRelative(-8.344f, -6.748f)
                arcToRelative(2.343f, 2.343f, 0f, true, true, -0.002f, 4.686f)
                arcToRelative(2.343f, 2.343f, 0f, false, true, 0.002f, -4.686f)
                close()
            }
        }.build()
        return _Abstract!!
    }

@Suppress("ObjectPropertyName")
private var _Abstract: ImageVector? = null
