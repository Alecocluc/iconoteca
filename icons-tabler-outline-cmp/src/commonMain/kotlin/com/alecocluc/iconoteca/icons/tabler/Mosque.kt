package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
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
                moveTo(13.5f, 5.49f)
                arcToRelative(1.764f, 1.764f, 0f, false, true, -2.5f, -2.49f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 6f)
                verticalLineToRelative(3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 21f)
                arcToRelative(8.9f, 8.9f, 0f, false, false, 1f, -3.67f)
                curveToRelative(0f, -2f, -0.92f, -3.25f, -3.24f, -4.51f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -4.76f, -3.82f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -4.76f, 3.82f)
                curveToRelative(-2.32f, 1.26f, -3.24f, 2.55f, -3.24f, 4.51f)
                arcToRelative(8.9f, 8.9f, 0f, false, false, 1f, 3.67f)
                horizontalLineToRelative(14f)
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
