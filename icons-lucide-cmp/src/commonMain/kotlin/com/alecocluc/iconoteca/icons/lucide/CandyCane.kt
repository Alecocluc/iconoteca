package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.CandyCane: ImageVector
    get() {
        if (_CandyCane != null) {
            return _CandyCane!!
        }
        _CandyCane = ImageVector.Builder(
            name = "CandyCane",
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
                moveToRelative(10.8f, 5f)
                lineToRelative(2.111f, 4.223f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(17.75f, 7f)
                lineTo(15f, 2.1f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(4.874f, 14.647f)
                lineToRelative(2.12f, 4.24f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5.7f, 21f)
                arcToRelative(2f, 2f, 0f, false, true, -3.5f, -2f)
                lineToRelative(8.6f, -14f)
                arcToRelative(6f, 6f, 0f, false, true, 10.4f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -3.464f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, -3.464f, -2f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(7.906f, 9.712f)
                lineToRelative(2.005f, 4.411f)
            }
        }.build()
        return _CandyCane!!
    }

@Suppress("ObjectPropertyName")
private var _CandyCane: ImageVector? = null
