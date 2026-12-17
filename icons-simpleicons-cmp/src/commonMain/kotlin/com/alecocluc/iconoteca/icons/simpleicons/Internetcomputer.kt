package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Internetcomputer: ImageVector
    get() {
        if (_Internetcomputer != null) {
            return _Internetcomputer!!
        }
        _Internetcomputer = ImageVector.Builder(
            name = "Internetcomputer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.264f, 6.24f)
                curveToRelative(-2.52f, 0f, -5.376f, 3.024f, -6.264f, 3.984f)
                curveToRelative(-0.72f, -0.792f, -3.696f, -3.984f, -6.264f, -3.984f)
                curveTo(2.568f, 6.24f, 0f, 8.832f, 0f, 12f)
                curveToRelative(0f, 3.168f, 2.568f, 5.76f, 5.736f, 5.76f)
                curveToRelative(2.52f, 0f, 5.376f, -3.024f, 6.264f, -3.984f)
                curveToRelative(0.72f, 0.792f, 3.696f, 3.984f, 6.264f, 3.984f)
                curveTo(21.432f, 17.76f, 24f, 15.168f, 24f, 12f)
                curveToRelative(0f, -3.168f, -2.568f, -5.76f, -5.736f, -5.76f)
                close()
                moveTo(5.736f, 15.384f)
                arcTo(3.38f, 3.38f, 0f, false, true, 2.352f, 12f)
                arcToRelative(3.395f, 3.395f, 0f, false, true, 3.384f, -3.384f)
                curveToRelative(1.176f, 0f, 3.24f, 1.8f, 4.68f, 3.384f)
                curveToRelative(-0.408f, 0.456f, -3.144f, 3.384f, -4.68f, 3.384f)
                close()
                moveToRelative(12.528f, 0f)
                curveToRelative(-1.176f, 0f, -3.24f, -1.8f, -4.68f, -3.384f)
                curveToRelative(0.408f, -0.456f, 3.168f, -3.384f, 4.68f, -3.384f)
                arcTo(3.38f, 3.38f, 0f, false, true, 21.648f, 12f)
                curveToRelative(-0.024f, 1.872f, -1.536f, 3.384f, -3.384f, 3.384f)
                close()
            }
        }.build()
        return _Internetcomputer!!
    }

@Suppress("ObjectPropertyName")
private var _Internetcomputer: ImageVector? = null
