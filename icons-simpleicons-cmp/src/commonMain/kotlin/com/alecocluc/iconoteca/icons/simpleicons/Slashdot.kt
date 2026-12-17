package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Slashdot: ImageVector
    get() {
        if (_Slashdot != null) {
            return _Slashdot!!
        }
        _Slashdot = ImageVector.Builder(
            name = "Slashdot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.777f, 0f)
                lineTo(7.037f, 24f)
                horizontalLineTo(1.868f)
                lineTo(14.605f, 0f)
                horizontalLineToRelative(5.172f)
                close()
                moveToRelative(2.354f, 19.801f)
                curveToRelative(0f, 2.268f, -1.841f, 4.105f, -4.109f, 4.105f)
                reflectiveCurveToRelative(-4.107f, -1.838f, -4.107f, -4.105f)
                reflectiveCurveToRelative(1.839f, -4.107f, 4.107f, -4.107f)
                reflectiveCurveToRelative(4.109f, 1.839f, 4.109f, 4.107f)
                close()
            }
        }.build()
        return _Slashdot!!
    }

@Suppress("ObjectPropertyName")
private var _Slashdot: ImageVector? = null
