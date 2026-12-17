package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FrancSign: ImageVector
    get() {
        if (_FrancSign != null) {
            return _FrancSign!!
        }
        _FrancSign = ImageVector.Builder(
            name = "FrancSign",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 32f)
                curveTo(62.3f, 32f, 48f, 46.3f, 48f, 64f)
                lineToRelative(0f, 256f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -80f)
                lineToRelative(88f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-88f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(144f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-144f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(176f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(80f, 32f)
                close()
            }
        }.build()
        return _FrancSign!!
    }

@Suppress("ObjectPropertyName")
private var _FrancSign: ImageVector? = null
