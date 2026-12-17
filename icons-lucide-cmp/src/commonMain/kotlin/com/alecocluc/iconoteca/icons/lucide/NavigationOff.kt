package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.NavigationOff: ImageVector
    get() {
        if (_NavigationOff != null) {
            return _NavigationOff!!
        }
        _NavigationOff = ImageVector.Builder(
            name = "NavigationOff",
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
                moveTo(8.43f, 8.43f)
                lineTo(3f, 11f)
                lineToRelative(8f, 2f)
                lineToRelative(2f, 8f)
                lineToRelative(2.57f, -5.43f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(17.39f, 11.73f)
                lineTo(22f, 2f)
                lineToRelative(-9.73f, 4.61f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2f, 2f)
                lineTo(22f, 22f)
            }
        }.build()
        return _NavigationOff!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationOff: ImageVector? = null
