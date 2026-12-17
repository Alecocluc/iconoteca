package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RubleSign: ImageVector
    get() {
        if (_RubleSign != null) {
            return _RubleSign!!
        }
        _RubleSign = ImageVector.Builder(
            name = "RubleSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 32f)
                curveTo(94.3f, 32f, 80f, 46.3f, 80f, 64f)
                lineToRelative(0f, 208f)
                lineToRelative(-40f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-40f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(152f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-152f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(112f, 0f)
                curveToRelative(79.5f, 0f, 144f, -64.5f, 144f, -144f)
                reflectiveCurveTo(335.5f, 32f, 256f, 32f)
                lineTo(112f, 32f)
                close()
                moveTo(256f, 256f)
                lineToRelative(-112f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(112f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                reflectiveCurveToRelative(-35.8f, 80f, -80f, 80f)
                close()
            }
        }.build()
        return _RubleSign!!
    }

@Suppress("ObjectPropertyName")
private var _RubleSign: ImageVector? = null
