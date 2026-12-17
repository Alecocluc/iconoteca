package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.StarMinus: ImageVector
    get() {
        if (_StarMinus != null) {
            return _StarMinus!!
        }
        _StarMinus = ImageVector.Builder(
            name = "StarMinus",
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
                moveTo(15f, 18f)
                horizontalLineToRelative(6f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(17.688f, 14f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 0.416f, -0.568f)
                lineToRelative(3.736f, -3.638f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.294f, -0.905f)
                lineToRelative(-5.166f, -0.755f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, -1.595f, -1.16f)
                lineToRelative(-2.31f, -4.68f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.95f, 0.001f)
                lineTo(9.216f, 6.974f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, -1.597f, 1.16f)
                lineToRelative(-5.165f, 0.755f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.294f, 0.906f)
                lineToRelative(3.736f, 3.637f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 0.611f, 1.879f)
                lineToRelative(-0.88f, 5.139f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, 0.769f, 0.56f)
                lineToRelative(4.617f, -2.428f)
                lineToRelative(0.027f, -0.014f)
            }
        }.build()
        return _StarMinus!!
    }

@Suppress("ObjectPropertyName")
private var _StarMinus: ImageVector? = null
