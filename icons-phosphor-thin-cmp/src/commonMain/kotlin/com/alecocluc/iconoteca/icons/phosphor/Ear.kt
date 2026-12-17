package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Ear: ImageVector
    get() {
        if (_Ear != null) {
            return _Ear!!
        }
        _Ear = ImageVector.Builder(
            name = "Ear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(76f, 76f, 0f, false, false, -152f, 0f)
                curveToRelative(0f, 28.4f, 9.55f, 37.61f, 18.79f, 46.52f)
                curveTo(79.25f, 158.67f, 88f, 167.11f, 88f, 188f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                curveToRelative(11.37f, 0f, 20.83f, -4.76f, 28.92f, -14.55f)
                arcToRelative(4f, 4f, 0f, false, true, 6.16f, 5.1f)
                curveTo(153.52f, 230.13f, 141.71f, 236f, 128f, 236f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                curveToRelative(0f, -17.49f, -6.84f, -24.09f, -14.76f, -31.72f)
                curveTo(55.28f, 146.68f, 44f, 135.79f, 44f, 104f)
                arcToRelative(84f, 84f, 0f, false, true, 168f, 0f)
                close()
                moveToRelative(-36.14f, 60.54f)
                arcTo(4f, 4f, 0f, false, false, 170.4f, 166f)
                arcToRelative(12f, 12f, 0f, false, true, -22.4f, -6f)
                curveToRelative(0f, -10.67f, 5.44f, -17.92f, 11.2f, -25.6f)
                curveTo(165.49f, 126f, 172f, 117.33f, 172f, 104f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                curveToRelative(0f, 10.67f, -5.44f, 17.92f, -11.2f, 25.6f)
                curveTo(146.51f, 138f, 140f, 146.67f, 140f, 160f)
                arcToRelative(20f, 20f, 0f, false, false, 37.32f, 10f)
                arcTo(4f, 4f, 0f, false, false, 175.86f, 164.54f)
                close()
            }
        }.build()
        return _Ear!!
    }

@Suppress("ObjectPropertyName")
private var _Ear: ImageVector? = null
