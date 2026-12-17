package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Canary: ImageVector
    get() {
        if (_Canary != null) {
            return _Canary!!
        }
        _Canary = ImageVector.Builder(
            name = "Canary",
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
                moveTo(12f, 20f)
                verticalLineToRelative(-2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15f, 8.01f)
                verticalLineToRelative(0.01f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 17f)
                lineToRelative(8f, -8f)
                verticalLineToRelative(-1f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                horizontalLineToRelative(2f)
                lineToRelative(-2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(7f, 7f, 0f, false, true, -13.215f, 3.223f)
            }
        }.build()
        return _Canary!!
    }

@Suppress("ObjectPropertyName")
private var _Canary: ImageVector? = null
