package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.CircleOpenArrowLeft: ImageVector
    get() {
        if (_CircleOpenArrowLeft != null) {
            return _CircleOpenArrowLeft!!
        }
        _CircleOpenArrowLeft = ImageVector.Builder(
            name = "CircleOpenArrowLeft",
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
                moveTo(20.066f, 8.002f)
                arcToRelative(9f, 9f, 0f, true, false, 0.934f, 3.998f)
                horizontalLineToRelative(-13f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 8f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
            }
        }.build()
        return _CircleOpenArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOpenArrowLeft: ImageVector? = null
