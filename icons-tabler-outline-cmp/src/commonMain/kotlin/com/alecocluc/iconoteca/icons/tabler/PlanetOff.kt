package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.PlanetOff: ImageVector
    get() {
        if (_PlanetOff != null) {
            return _PlanetOff!!
        }
        _PlanetOff = ImageVector.Builder(
            name = "PlanetOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7.042f, 7.059f)
                arcToRelative(7f, 7f, 0f, false, false, 9.908f, 9.89f)
                moveToRelative(1.581f, -2.425f)
                arcToRelative(7f, 7f, 0f, false, false, -9.057f, -9.054f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 3f)
                lineToRelative(18f, 18f)
            }
        }.build()
        return _PlanetOff!!
    }

@Suppress("ObjectPropertyName")
private var _PlanetOff: ImageVector? = null
