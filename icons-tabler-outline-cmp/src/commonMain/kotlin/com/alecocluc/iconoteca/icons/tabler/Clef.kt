package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Clef: ImageVector
    get() {
        if (_Clef != null) {
            return _Clef!!
        }
        _Clef = ImageVector.Builder(
            name = "Clef",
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
                moveTo(16f, 12f)
                arcToRelative(4.16f, 4.16f, 0f, false, true, -5.62f, 3.89f)
                arcToRelative(3.78f, 3.78f, 0f, false, true, -2.38f, -3.39f)
                arcToRelative(3.42f, 3.42f, 0f, false, true, 2.34f, -3.38f)
                lineToRelative(3.79f, -1.42f)
                arcToRelative(2.89f, 2.89f, 0f, false, false, 1.87f, -2.7f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
            }
        }.build()
        return _Clef!!
    }

@Suppress("ObjectPropertyName")
private var _Clef: ImageVector? = null
