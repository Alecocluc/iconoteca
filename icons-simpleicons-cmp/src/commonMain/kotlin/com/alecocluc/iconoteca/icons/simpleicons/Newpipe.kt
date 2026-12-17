package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Newpipe: ImageVector
    get() {
        if (_Newpipe != null) {
            return _Newpipe!!
        }
        _Newpipe = ImageVector.Builder(
            name = "Newpipe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.988f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -0.012f, 0f)
                close()
                moveToRelative(-4.38f, 4.608f)
                reflectiveCurveToRelative(1.512f, 0.888f, 3.672f, 2.16f)
                curveTo(13.848f, 8.28f, 17.304f, 10.32f, 20.16f, 12f)
                arcToRelative(5976.548f, 5976.548f, 0f, false, false, -8.736f, 5.16f)
                verticalLineToRelative(-2.675f)
                curveToRelative(1.07f, -0.63f, 2.467f, -1.455f, 4.224f, -2.485f)
                curveToRelative(-1.296f, -0.768f, -2.856f, -1.703f, -4.032f, -2.375f)
                lineToRelative(-1.68f, -0.985f)
                verticalLineToRelative(9.399f)
                lineToRelative(-2.328f, 1.377f)
                close()
            }
        }.build()
        return _Newpipe!!
    }

@Suppress("ObjectPropertyName")
private var _Newpipe: ImageVector? = null
