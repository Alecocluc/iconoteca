package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Unocss: ImageVector
    get() {
        if (_Unocss != null) {
            return _Unocss!!
        }
        _Unocss = ImageVector.Builder(
            name = "Unocss",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.8602f, 18.3991f)
                curveToRelative(0f, -3.0761f, 2.4938f, -5.5699f, 5.5699f, -5.5699f)
                reflectiveCurveTo(24f, 15.323f, 24f, 18.3991f)
                curveToRelative(0f, 3.0762f, -2.4938f, 5.5699f, -5.5699f, 5.5699f)
                reflectiveCurveToRelative(-5.5699f, -2.4937f, -5.5699f, -5.5699f)
                close()
                moveTo(12.8602f, 5.6009f)
                curveToRelative(0f, -3.0762f, 2.4938f, -5.57f, 5.5699f, -5.57f)
                reflectiveCurveTo(24f, 2.5248f, 24f, 5.601f)
                verticalLineToRelative(5.0129f)
                arcToRelative(0.557f, 0.557f, 0f, false, true, -0.557f, 0.5569f)
                horizontalLineTo(13.4172f)
                arcToRelative(0.557f, 0.557f, 0f, false, true, -0.557f, -0.5569f)
                verticalLineToRelative(-5.013f)
                close()
                moveTo(11.1398f, 18.3991f)
                curveToRelative(0f, 3.0762f, -2.4937f, 5.5699f, -5.5699f, 5.5699f)
                curveTo(2.4937f, 23.969f, 0f, 21.4753f, 0f, 18.3991f)
                verticalLineToRelative(-5.0129f)
                arcToRelative(0.557f, 0.557f, 0f, false, true, 0.557f, -0.557f)
                horizontalLineToRelative(10.0258f)
                arcToRelative(0.557f, 0.557f, 0f, false, true, 0.557f, 0.557f)
                verticalLineToRelative(5.0129f)
                close()
            }
        }.build()
        return _Unocss!!
    }

@Suppress("ObjectPropertyName")
private var _Unocss: ImageVector? = null
