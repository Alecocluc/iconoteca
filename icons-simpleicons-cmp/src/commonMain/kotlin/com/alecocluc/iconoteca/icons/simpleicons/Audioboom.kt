package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Audioboom: ImageVector
    get() {
        if (_Audioboom != null) {
            return _Audioboom!!
        }
        _Audioboom = ImageVector.Builder(
            name = "Audioboom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                curveTo(5.373f, 24f, 0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.373f, 12f, 12f)
                reflectiveCurveToRelative(-5.373f, 12f, -12f, 12f)
                close()
                moveTo(7.425f, 3.214f)
                curveToRelative(-0.621f, 0f, -1.125f, 0.503f, -1.125f, 1.124f)
                verticalLineToRelative(6f)
                arcToRelative(1.124f, 1.124f, 0f, false, false, 2.25f, 0f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.62f, -0.504f, -1.124f, -1.125f, -1.124f)
                close()
                moveToRelative(0f, 9.314f)
                curveToRelative(-0.621f, 0f, -1.125f, 0.503f, -1.125f, 1.125f)
                verticalLineToRelative(6f)
                arcToRelative(1.124f, 1.124f, 0f, false, false, 2.25f, 0f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.622f, -0.504f, -1.125f, -1.125f, -1.125f)
                close()
                moveToRelative(4.152f, -6.856f)
                curveToRelative(-0.621f, 0f, -1.125f, 0.504f, -1.125f, 1.125f)
                verticalLineToRelative(10.388f)
                arcToRelative(1.124f, 1.124f, 0f, false, false, 2.25f, 0f)
                verticalLineTo(6.797f)
                curveToRelative(0f, -0.621f, -0.504f, -1.125f, -1.125f, -1.125f)
                close()
                moveToRelative(4.151f, 6.856f)
                curveToRelative(-0.62f, 0f, -1.124f, 0.503f, -1.124f, 1.125f)
                verticalLineToRelative(1.056f)
                arcToRelative(1.124f, 1.124f, 0f, true, false, 2.249f, 0f)
                verticalLineToRelative(-1.056f)
                curveToRelative(0f, -0.622f, -0.504f, -1.125f, -1.125f, -1.125f)
                close()
                moveToRelative(0f, -4.37f)
                curveToRelative(-0.62f, 0f, -1.124f, 0.503f, -1.124f, 1.124f)
                verticalLineToRelative(1.056f)
                arcToRelative(1.124f, 1.124f, 0f, false, false, 2.249f, 0f)
                verticalLineTo(9.282f)
                curveToRelative(0f, -0.62f, -0.504f, -1.124f, -1.125f, -1.124f)
                close()
                moveToRelative(4.152f, 2.422f)
                curveToRelative(-0.62f, 0f, -1.124f, 0.503f, -1.124f, 1.124f)
                verticalLineToRelative(0.574f)
                arcToRelative(1.124f, 1.124f, 0f, true, false, 2.249f, 0f)
                verticalLineToRelative(-0.574f)
                curveToRelative(0f, -0.62f, -0.504f, -1.124f, -1.125f, -1.124f)
                close()
            }
        }.build()
        return _Audioboom!!
    }

@Suppress("ObjectPropertyName")
private var _Audioboom: ImageVector? = null
