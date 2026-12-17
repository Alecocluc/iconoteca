package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wearos: ImageVector
    get() {
        if (_Wearos != null) {
            return _Wearos!!
        }
        _Wearos = ImageVector.Builder(
            name = "Wearos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.416f, 21.1346f)
                curveToRelative(-0.9687f, 0f, -1.8938f, -0.56f, -2.3135f, -1.5015f)
                lineTo(0.2193f, 6.4198f)
                curveTo(-0.3488f, 5.1432f, 0.2248f, 3.6472f, 1.5014f, 3.079f)
                curveToRelative(1.2767f, -0.5681f, 2.7727f, 0.0055f, 3.3408f, 1.2821f)
                lineToRelative(5.8832f, 13.2133f)
                curveToRelative(0.5681f, 1.2767f, -0.0055f, 2.7727f, -1.2821f, 3.3408f)
                arcToRelative(2.5254f, 2.5254f, 0f, false, true, -1.0273f, 0.2194f)
                close()
                moveToRelative(7.1952f, 0.0368f)
                curveToRelative(-0.891f, 0f, -1.7412f, -0.515f, -2.1268f, -1.3816f)
                lineTo(7.39f, 6.1024f)
                curveTo(6.867f, 4.9279f, 7.3955f, 3.5532f, 8.5686f, 3.03f)
                curveToRelative(1.173f, -0.5218f, 2.5492f, 0.0054f, 3.0724f, 1.1785f)
                lineToRelative(6.0943f, 13.6888f)
                curveToRelative(0.5232f, 1.1745f, -0.0054f, 2.5492f, -1.1785f, 3.0724f)
                arcToRelative(2.3111f, 2.3111f, 0f, false, true, -0.9456f, 0.2017f)
                close()
                moveTo(24f, 5.195f)
                arcToRelative(2.3271f, 2.3271f, 0f, false, true, -2.3271f, 2.327f)
                arcToRelative(2.3271f, 2.3271f, 0f, false, true, -2.3271f, -2.327f)
                arcToRelative(2.3271f, 2.3271f, 0f, false, true, 2.327f, -2.3271f)
                arcTo(2.3271f, 2.3271f, 0f, false, true, 24f, 5.1949f)
                close()
                moveToRelative(-2.6119f, 5.116f)
                arcToRelative(2.4892f, 2.4892f, 0f, false, true, -2.4892f, 2.4893f)
                arcToRelative(2.4892f, 2.4892f, 0f, false, true, -2.4893f, -2.4892f)
                arcToRelative(2.4892f, 2.4892f, 0f, false, true, 2.4893f, -2.4893f)
                arcToRelative(2.4892f, 2.4892f, 0f, false, true, 2.4892f, 2.4893f)
                close()
            }
        }.build()
        return _Wearos!!
    }

@Suppress("ObjectPropertyName")
private var _Wearos: ImageVector? = null
