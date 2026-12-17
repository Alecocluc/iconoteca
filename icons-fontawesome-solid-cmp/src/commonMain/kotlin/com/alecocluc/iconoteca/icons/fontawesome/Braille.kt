package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Braille: ImageVector
    get() {
        if (_Braille != null) {
            return _Braille!!
        }
        _Braille = ImageVector.Builder(
            name = "Braille",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 144f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(0f, 136f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                close()
                moveToRelative(0f, 56f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                reflectiveCurveToRelative(-35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                reflectiveCurveToRelative(35.8f, 80f, 80f, 80f)
                close()
                moveToRelative(248f, -80f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
                moveToRelative(56f, 0f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                reflectiveCurveToRelative(35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                close()
                moveTo(304f, 232f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveToRelative(0f, 104f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(0f, -192f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
            }
        }.build()
        return _Braille!!
    }

@Suppress("ObjectPropertyName")
private var _Braille: ImageVector? = null
