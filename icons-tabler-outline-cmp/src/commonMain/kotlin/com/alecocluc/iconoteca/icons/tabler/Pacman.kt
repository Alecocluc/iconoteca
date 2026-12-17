package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Pacman: ImageVector
    get() {
        if (_Pacman != null) {
            return _Pacman!!
        }
        _Pacman = ImageVector.Builder(
            name = "Pacman",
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
                moveTo(6.636f, 5.636f)
                arcToRelative(9f, 9f, 0f, false, true, 13.397f, 0.747f)
                lineToRelative(-5.619f, 5.617f)
                lineToRelative(5.619f, 5.617f)
                arcToRelative(9f, 9f, 0f, true, true, -13.397f, -11.981f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(11.5f, 7.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
            }
        }.build()
        return _Pacman!!
    }

@Suppress("ObjectPropertyName")
private var _Pacman: ImageVector? = null
