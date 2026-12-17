package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Milanote: ImageVector
    get() {
        if (_Milanote != null) {
            return _Milanote!!
        }
        _Milanote = ImageVector.Builder(
            name = "Milanote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(6.627f, 0f, 12f, 5.373f, 12f, 12f)
                reflectiveCurveToRelative(-5.373f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 12.943f)
                lineTo(15.057f, 16f)
                horizontalLineTo(8.943f)
                close()
                moveToRelative(4f, -4f)
                verticalLineToRelative(6.114f)
                lineTo(12.943f, 12f)
                close()
                moveToRelative(-8f, 6.114f)
                verticalLineTo(8.943f)
                lineTo(11.057f, 12f)
                close()
                moveToRelative(8.917f, 2.227f)
                arcToRelative(0.665f, 0.665f, 0f, false, false, 0.367f, -0.367f)
                lineToRelative(-0.003f, 0.009f)
                arcToRelative(0.665f, 0.665f, 0f, false, false, 0.052f, -0.26f)
                verticalLineTo(7.334f)
                arcToRelative(0.667f, 0.667f, 0f, false, false, -1.138f, -0.471f)
                lineTo(12f, 11.057f)
                lineTo(7.805f, 6.862f)
                arcToRelative(0.667f, 0.667f, 0f, false, false, -1.138f, 0.471f)
                verticalLineToRelative(9.334f)
                arcToRelative(0.667f, 0.667f, 0f, false, false, 0.666f, 0.666f)
                horizontalLineToRelative(9.334f)
                curveToRelative(0.092f, 0f, 0.18f, -0.018f, 0.26f, -0.052f)
                lineToRelative(-0.01f, 0.004f)
                close()
            }
        }.build()
        return _Milanote!!
    }

@Suppress("ObjectPropertyName")
private var _Milanote: ImageVector? = null
