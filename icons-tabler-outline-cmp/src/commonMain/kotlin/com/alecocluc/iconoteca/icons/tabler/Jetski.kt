package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Jetski: ImageVector
    get() {
        if (_Jetski != null) {
            return _Jetski!!
        }
        _Jetski = ImageVector.Builder(
            name = "Jetski",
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
                moveTo(10f, 5f)
                horizontalLineToRelative(1.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.882f, 0.53f)
                lineToRelative(1.718f, 3.22f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3.485f, 16.94f)
                lineToRelative(0.136f, 0.545f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, 1.515f)
                horizontalLineToRelative(7.439f)
                arcToRelative(10f, 10f, 0f, false, false, 8f, -4f)
                curveToRelative(0f, -6f, -5f, -8f, -5f, -8f)
                curveToRelative(-1.889f, 2.518f, -5.852f, 4f, -9f, 4f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.328f, 0.163f, 2.652f, 0.485f, 3.94f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3.25f, 15f)
                horizontalLineToRelative(17.75f)
            }
        }.build()
        return _Jetski!!
    }

@Suppress("ObjectPropertyName")
private var _Jetski: ImageVector? = null
