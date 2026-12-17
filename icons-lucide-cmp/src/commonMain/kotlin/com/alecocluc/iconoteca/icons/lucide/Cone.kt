package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Cone: ImageVector
    get() {
        if (_Cone != null) {
            return _Cone!!
        }
        _Cone = ImageVector.Builder(
            name = "Cone",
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
                moveToRelative(20.9f, 18.55f)
                lineToRelative(-8f, -15.98f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineToRelative(-8f, 15.98f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 19f)
                arcToRelative(9f, 3f, 0f, true, false, 18f, 0f)
                arcToRelative(9f, 3f, 0f, true, false, -18f, 0f)
                close()
            }
        }.build()
        return _Cone!!
    }

@Suppress("ObjectPropertyName")
private var _Cone: ImageVector? = null
