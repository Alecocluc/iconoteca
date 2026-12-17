package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Contributorcovenant: ImageVector
    get() {
        if (_Contributorcovenant != null) {
            return _Contributorcovenant!!
        }
        _Contributorcovenant = ImageVector.Builder(
            name = "Contributorcovenant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.688f, 0f)
                curveToRelative(-6.627f, 0f, -12f, 5.373f, -12f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 10.624f, -6.412f)
                arcToRelative(10.484f, 10.484f, 0f, false, true, -8.374f, 4.162f)
                curveToRelative(-5.799f, 0f, -10.5f, -4.701f, -10.5f, -10.5f)
                reflectiveCurveTo(9.14f, 0.75f, 14.938f, 0.75f)
                curveToRelative(1.001f, 0f, 1.97f, 0.14f, 2.887f, 0.402f)
                arcTo(11.956f, 11.956f, 0f, false, false, 12.688f, 0f)
                close()
                moveToRelative(2.438f, 2.25f)
                arcToRelative(9f, 9f, 0f, true, false, 7.967f, 13.19f)
                arcToRelative(7.875f, 7.875f, 0f, true, true, -4.115f, -12.326f)
                arcToRelative(8.962f, 8.962f, 0f, false, false, -3.852f, -0.864f)
                close()
            }
        }.build()
        return _Contributorcovenant!!
    }

@Suppress("ObjectPropertyName")
private var _Contributorcovenant: ImageVector? = null
