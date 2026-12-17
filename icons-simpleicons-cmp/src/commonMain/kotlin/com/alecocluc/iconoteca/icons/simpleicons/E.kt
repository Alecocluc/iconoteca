package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.E: ImageVector
    get() {
        if (_E != null) {
            return _E!!
        }
        _E = ImageVector.Builder(
            name = "E",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.004f, 12.004f)
                arcTo(12.012f, 12.012f, 0f, false, false, 12f, 24f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, 2.266f, -2.266f)
                arcTo(2.27f, 2.27f, 0f, false, false, 12f, 19.467f)
                curveToRelative(-4.116f, 0f, -7.463f, -3.347f, -7.463f, -7.463f)
                reflectiveCurveTo(7.884f, 4.541f, 12f, 4.541f)
                curveToRelative(3.323f, 0f, 6.15f, 2.186f, 7.111f, 5.197f)
                horizontalLineTo(12f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -2.266f, 2.266f)
                arcTo(2.27f, 2.27f, 0f, false, false, 12f, 14.27f)
                horizontalLineToRelative(9.73f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, 2.266f, -2.266f)
                arcTo(12.02f, 12.02f, 0f, false, false, 12f, 0f)
                curveTo(5.385f, 0.008f, 0.004f, 5.39f, 0.004f, 12.004f)
            }
        }.build()
        return _E!!
    }

@Suppress("ObjectPropertyName")
private var _E: ImageVector? = null
