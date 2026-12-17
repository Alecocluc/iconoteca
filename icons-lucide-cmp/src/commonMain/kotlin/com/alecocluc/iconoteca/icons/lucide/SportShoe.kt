package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.SportShoe: ImageVector
    get() {
        if (_SportShoe != null) {
            return _SportShoe!!
        }
        _SportShoe = ImageVector.Builder(
            name = "SportShoe",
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
                moveToRelative(15f, 10.42f)
                lineToRelative(4.8f, -5.07f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 18f)
                horizontalLineToRelative(3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9.5f, 22f)
                lineTo(21.414f, 9.415f)
                arcTo(2f, 2f, 0f, false, false, 21.2f, 6.4f)
                lineToRelative(-5.61f, -4.208f)
                arcTo(1f, 1f, 0f, false, false, 14f, 3f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -1.394f, 1.906f)
                lineTo(8.677f, 8.053f)
                arcTo(1f, 1f, 0f, false, false, 8f, 9f)
                curveToRelative(-0.155f, 6.393f, -2.082f, 9f, -4f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                horizontalLineToRelative(14f)
            }
        }.build()
        return _SportShoe!!
    }

@Suppress("ObjectPropertyName")
private var _SportShoe: ImageVector? = null
