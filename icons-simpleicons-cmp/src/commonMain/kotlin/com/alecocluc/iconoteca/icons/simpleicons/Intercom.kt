package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Intercom: ImageVector
    get() {
        if (_Intercom != null) {
            return _Intercom!!
        }
        _Intercom = ImageVector.Builder(
            name = "Intercom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 0f)
                horizontalLineTo(3f)
                curveTo(1.343f, 0f, 0f, 1.343f, 0f, 3f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.658f, 1.343f, 3f, 3f, 3f)
                horizontalLineToRelative(18f)
                curveToRelative(1.658f, 0f, 3f, -1.342f, 3f, -3f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.657f, -1.342f, -3f, -3f, -3f)
                close()
                moveToRelative(-5.801f, 4.399f)
                curveToRelative(0f, -0.44f, 0.36f, -0.8f, 0.802f, -0.8f)
                curveToRelative(0.44f, 0f, 0.8f, 0.36f, 0.8f, 0.8f)
                verticalLineToRelative(10.688f)
                curveToRelative(0f, 0.442f, -0.36f, 0.801f, -0.8f, 0.801f)
                curveToRelative(-0.443f, 0f, -0.802f, -0.359f, -0.802f, -0.801f)
                verticalLineTo(4.399f)
                close()
                moveTo(11.2f, 3.994f)
                curveToRelative(0f, -0.44f, 0.357f, -0.799f, 0.8f, -0.799f)
                reflectiveCurveToRelative(0.8f, 0.359f, 0.8f, 0.799f)
                verticalLineToRelative(11.602f)
                curveToRelative(0f, 0.44f, -0.357f, 0.8f, -0.8f, 0.8f)
                reflectiveCurveToRelative(-0.8f, -0.36f, -0.8f, -0.8f)
                verticalLineTo(3.994f)
                close()
                moveToRelative(-4f, 0.405f)
                curveToRelative(0f, -0.44f, 0.359f, -0.8f, 0.799f, -0.8f)
                curveToRelative(0.443f, 0f, 0.802f, 0.36f, 0.802f, 0.8f)
                verticalLineToRelative(10.688f)
                curveToRelative(0f, 0.442f, -0.36f, 0.801f, -0.802f, 0.801f)
                curveToRelative(-0.44f, 0f, -0.799f, -0.359f, -0.799f, -0.801f)
                verticalLineTo(4.399f)
                close()
                moveTo(3.199f, 6f)
                curveToRelative(0f, -0.442f, 0.36f, -0.8f, 0.802f, -0.8f)
                curveToRelative(0.44f, 0f, 0.799f, 0.358f, 0.799f, 0.8f)
                verticalLineToRelative(7.195f)
                curveToRelative(0f, 0.441f, -0.359f, 0.8f, -0.799f, 0.8f)
                curveToRelative(-0.443f, 0f, -0.802f, -0.36f, -0.802f, -0.8f)
                verticalLineTo(6f)
                close()
                moveTo(20.52f, 18.202f)
                curveToRelative(-0.123f, 0.105f, -3.086f, 2.593f, -8.52f, 2.593f)
                curveToRelative(-5.433f, 0f, -8.397f, -2.486f, -8.521f, -2.593f)
                curveToRelative(-0.335f, -0.288f, -0.375f, -0.792f, -0.086f, -1.128f)
                curveToRelative(0.285f, -0.334f, 0.79f, -0.375f, 1.125f, -0.09f)
                curveToRelative(0.047f, 0.041f, 2.693f, 2.211f, 7.481f, 2.211f)
                curveToRelative(4.848f, 0f, 7.456f, -2.186f, 7.479f, -2.207f)
                curveToRelative(0.334f, -0.289f, 0.839f, -0.25f, 1.128f, 0.086f)
                curveToRelative(0.289f, 0.336f, 0.25f, 0.84f, -0.086f, 1.128f)
                close()
                moveToRelative(0.281f, -5.007f)
                curveToRelative(0f, 0.441f, -0.36f, 0.8f, -0.801f, 0.8f)
                curveToRelative(-0.441f, 0f, -0.801f, -0.36f, -0.801f, -0.8f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.442f, 0.361f, -0.8f, 0.801f, -0.8f)
                curveToRelative(0.441f, 0f, 0.801f, 0.357f, 0.801f, 0.8f)
                verticalLineToRelative(7.195f)
                close()
            }
        }.build()
        return _Intercom!!
    }

@Suppress("ObjectPropertyName")
private var _Intercom: ImageVector? = null
