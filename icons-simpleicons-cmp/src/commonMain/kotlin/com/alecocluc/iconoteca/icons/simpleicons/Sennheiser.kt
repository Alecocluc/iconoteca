package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sennheiser: ImageVector
    get() {
        if (_Sennheiser != null) {
            return _Sennheiser!!
        }
        _Sennheiser = ImageVector.Builder(
            name = "Sennheiser",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(24f)
                verticalLineTo(3f)
                close()
                moveToRelative(13.209f, 1.659f)
                curveToRelative(-1.428f, 0.548f, -2.799f, 1.757f, -3.905f, 4.182f)
                curveToRelative(-0.321f, 0.703f, -0.925f, 2.062f, -1.2f, 2.67f)
                curveToRelative(-2.224f, 4.882f, -3.364f, 5.932f, -6.72f, 5.932f)
                verticalLineTo(4.35f)
                horizontalLineTo(13.15f)
                curveToRelative(0.184f, -0.011f, 0.235f, 0.25f, 0.06f, 0.309f)
                close()
                moveToRelative(9.428f, 1.894f)
                verticalLineTo(19.65f)
                horizontalLineTo(10.851f)
                curveToRelative(-0.181f, 0.005f, -0.227f, -0.25f, -0.055f, -0.309f)
                curveToRelative(1.427f, -0.548f, 2.798f, -1.757f, 3.904f, -4.182f)
                curveToRelative(0.321f, -0.703f, 0.926f, -2.062f, 1.2f, -2.67f)
                curveToRelative(2.22f, -4.882f, 3.36f, -5.932f, 6.716f, -5.932f)
                close()
            }
        }.build()
        return _Sennheiser!!
    }

@Suppress("ObjectPropertyName")
private var _Sennheiser: ImageVector? = null
