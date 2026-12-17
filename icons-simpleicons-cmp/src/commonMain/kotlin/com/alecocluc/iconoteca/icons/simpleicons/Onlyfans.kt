package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Onlyfans: ImageVector
    get() {
        if (_Onlyfans != null) {
            return _Onlyfans!!
        }
        _Onlyfans = ImageVector.Builder(
            name = "Onlyfans",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4.003f)
                horizontalLineToRelative(-4.015f)
                curveToRelative(-3.45f, 0f, -5.3f, 0.197f, -6.748f, 1.957f)
                arcToRelative(7.996f, 7.996f, 0f, true, false, 2.103f, 9.211f)
                curveToRelative(3.182f, -0.231f, 5.39f, -2.134f, 6.085f, -5.173f)
                curveToRelative(0f, 0f, -2.399f, 0.585f, -4.43f, 0f)
                curveToRelative(4.018f, -0.777f, 6.333f, -3.037f, 7.005f, -5.995f)
                close()
                moveTo(5.61f, 11.999f)
                arcTo(2.391f, 2.391f, 0f, false, true, 9.28f, 9.97f)
                arcToRelative(2.966f, 2.966f, 0f, false, true, 2.998f, -2.528f)
                horizontalLineToRelative(0.008f)
                curveToRelative(-0.92f, 1.778f, -1.407f, 3.352f, -1.998f, 5.263f)
                arcTo(2.392f, 2.392f, 0f, false, true, 5.61f, 12f)
                close()
                moveToRelative(2.386f, -7.996f)
                arcToRelative(7.996f, 7.996f, 0f, true, false, 7.996f, 7.996f)
                arcToRelative(7.996f, 7.996f, 0f, false, false, -7.996f, -7.996f)
                close()
                moveToRelative(0f, 10.394f)
                arcTo(2.399f, 2.399f, 0f, true, true, 10.395f, 12f)
                arcToRelative(2.396f, 2.396f, 0f, false, true, -2.399f, 2.398f)
                close()
            }
        }.build()
        return _Onlyfans!!
    }

@Suppress("ObjectPropertyName")
private var _Onlyfans: ImageVector? = null
