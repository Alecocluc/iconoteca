package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lydia: ImageVector
    get() {
        if (_Lydia != null) {
            return _Lydia!!
        }
        _Lydia = ImageVector.Builder(
            name = "Lydia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(5.895f, 17.611f)
                arcToRelative(0.421f, 0.421f, 0f, false, true, -0.168f, 0.035f)
                horizontalLineToRelative(-1.155f)
                arcToRelative(0.608f, 0.608f, 0f, false, true, -0.56f, -0.377f)
                lineToRelative(-4f, -9.613f)
                lineToRelative(-3.991f, 9.607f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.56f, 0.377f)
                horizontalLineTo(6.273f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.385f, -0.59f)
                lineTo(10.91f, 5.575f)
                arcToRelative(0.793f, 0.793f, 0f, false, true, 0.726f, -0.475f)
                horizontalLineToRelative(0.748f)
                arcToRelative(0.792f, 0.792f, 0f, false, true, 0.726f, 0.48f)
                lineToRelative(5.003f, 11.482f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.218f, 0.549f)
                close()
            }
        }.build()
        return _Lydia!!
    }

@Suppress("ObjectPropertyName")
private var _Lydia: ImageVector? = null
