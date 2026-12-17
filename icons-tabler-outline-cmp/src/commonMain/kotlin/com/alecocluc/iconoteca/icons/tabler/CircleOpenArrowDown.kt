package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.CircleOpenArrowDown: ImageVector
    get() {
        if (_CircleOpenArrowDown != null) {
            return _CircleOpenArrowDown!!
        }
        _CircleOpenArrowDown = ImageVector.Builder(
            name = "CircleOpenArrowDown",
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
                moveTo(15.998f, 3.934f)
                arcToRelative(9f, 9f, 0f, true, true, -3.998f, -0.934f)
                verticalLineToRelative(13f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16f, 12f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
            }
        }.build()
        return _CircleOpenArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOpenArrowDown: ImageVector? = null
