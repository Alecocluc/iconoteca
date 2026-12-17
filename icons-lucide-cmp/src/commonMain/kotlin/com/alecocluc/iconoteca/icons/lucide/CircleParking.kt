package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.CircleParking: ImageVector
    get() {
        if (_CircleParking != null) {
            return _CircleParking!!
        }
        _CircleParking = ImageVector.Builder(
            name = "CircleParking",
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
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 17f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                horizontalLineTo(9f)
            }
        }.build()
        return _CircleParking!!
    }

@Suppress("ObjectPropertyName")
private var _CircleParking: ImageVector? = null
