package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Banana: ImageVector
    get() {
        if (_Banana != null) {
            return _Banana!!
        }
        _Banana = ImageVector.Builder(
            name = "Banana",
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
                moveTo(20f, 6f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(9.09f, 9.09f, 0f, false, true, -4f, 8.08f)
                curveToRelative(-2f, 1.31f, -5f, 1.57f, -7f, 1.59f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, 1.16f, 1.81f)
                curveToRelative(2.69f, 1.2f, 9.46f, 3.44f, 14.35f, -1.66f)
                curveToRelative(4.49f, -4.74f, 1.49f, -11.82f, 1.49f, -11.82f)
            }
        }.build()
        return _Banana!!
    }

@Suppress("ObjectPropertyName")
private var _Banana: ImageVector? = null
