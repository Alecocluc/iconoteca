package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Cuboid: ImageVector
    get() {
        if (_Cuboid != null) {
            return _Cuboid!!
        }
        _Cuboid = ImageVector.Builder(
            name = "Cuboid",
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
                moveTo(10f, 22f)
                verticalLineToRelative(-8f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2.336f, 8.89f)
                lineTo(10f, 14f)
                lineToRelative(11.715f, -7.029f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(22f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, -0.971f, 1.715f)
                lineToRelative(-10f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, -2.138f, -0.05f)
                lineToRelative(-6f, -4f)
                arcTo(2f, 2f, 0f, false, true, 2f, 16f)
                verticalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, 0.971f, -1.715f)
                lineToRelative(10f, -6f)
                arcToRelative(2f, 2f, 0f, false, true, 2.138f, 0.05f)
                lineToRelative(6f, 4f)
                arcTo(2f, 2f, 0f, false, true, 22f, 8f)
                close()
            }
        }.build()
        return _Cuboid!!
    }

@Suppress("ObjectPropertyName")
private var _Cuboid: ImageVector? = null
