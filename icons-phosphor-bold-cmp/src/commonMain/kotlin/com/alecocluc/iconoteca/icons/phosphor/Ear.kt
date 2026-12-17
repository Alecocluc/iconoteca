package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Ear: ImageVector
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
                moveTo(220f, 104f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(68f, 68f, 0f, false, false, -136f, 0f)
                curveToRelative(0f, 25f, 7.58f, 32.3f, 16.35f, 40.76f)
                reflectiveCurveTo(96f, 163.71f, 96f, 188f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                curveToRelative(9f, 0f, 16.19f, -3.7f, 22.75f, -11.64f)
                arcToRelative(12f, 12f, 0f, false, true, 18.5f, 15.28f)
                curveTo(158.09f, 237.15f, 144.21f, 244f, 128f, 244f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, -56f)
                curveToRelative(0f, -14.09f, -4.63f, -18.56f, -12.31f, -26f)
                curveTo(49.13f, 151.86f, 36f, 139.19f, 36f, 104f)
                arcToRelative(92f, 92f, 0f, false, true, 184f, 0f)
                close()
                moveToRelative(-40.13f, 53.61f)
                arcToRelative(12f, 12f, 0f, false, false, -16.4f, 4.38f)
                arcToRelative(4f, 4f, 0f, false, true, -7.47f, -2f)
                curveToRelative(0f, -7.61f, 3.65f, -12.86f, 9.6f, -20.8f)
                curveTo(172f, 130.65f, 180f, 120f, 180f, 104f)
                arcToRelative(52f, 52f, 0f, false, false, -104f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                curveToRelative(0f, 7.61f, -3.65f, 12.86f, -9.6f, 20.8f)
                curveTo(140f, 133.35f, 132f, 144f, 132f, 160f)
                arcToRelative(28f, 28f, 0f, false, false, 52.25f, 14f)
                arcTo(12f, 12f, 0f, false, false, 179.87f, 157.61f)
                close()
            }
        }.build()
        return _Ear!!
    }

@Suppress("ObjectPropertyName")
private var _Ear: ImageVector? = null
