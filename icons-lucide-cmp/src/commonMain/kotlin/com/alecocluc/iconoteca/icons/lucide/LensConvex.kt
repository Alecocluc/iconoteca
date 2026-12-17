package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.LensConvex: ImageVector
    get() {
        if (_LensConvex != null) {
            return _LensConvex!!
        }
        _LensConvex = ImageVector.Builder(
            name = "LensConvex",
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
                moveTo(13.433f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.824f, 0.448f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 19.104f)
                arcToRelative(1f, 1f, 0f, false, true, -0.824f, 0.448f)
                horizontalLineToRelative(-2.866f)
                arcToRelative(1f, 1f, 0f, false, true, -0.824f, -0.448f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, -19.104f)
                arcTo(1f, 1f, 0f, false, true, 10.567f, 2f)
                close()
            }
        }.build()
        return _LensConvex!!
    }

@Suppress("ObjectPropertyName")
private var _LensConvex: ImageVector? = null
