package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Iceberg: ImageVector
    get() {
        if (_Iceberg != null) {
            return _Iceberg!!
        }
        _Iceberg = ImageVector.Builder(
            name = "Iceberg",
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
                moveTo(19f, 10f)
                lineToRelative(-2f, 9f)
                lineToRelative(-4f, 3f)
                lineToRelative(-3f, -5f)
                lineToRelative(-3f, -1f)
                lineToRelative(-2f, -6f)
                lineToRelative(2f, -5f)
                lineToRelative(3f, -2f)
                lineToRelative(3f, 3f)
                lineToRelative(4f, 1f)
                lineToRelative(2f, 3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 10f)
                horizontalLineToRelative(18f)
            }
        }.build()
        return _Iceberg!!
    }

@Suppress("ObjectPropertyName")
private var _Iceberg: ImageVector? = null
