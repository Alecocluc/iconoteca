package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Outline.ArrowTurnRightDown: ImageVector
    get() {
        if (_ArrowTurnRightDown != null) {
            return _ArrowTurnRightDown!!
        }
        _ArrowTurnRightDown = ImageVector.Builder(
            name = "ArrowTurnRightDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 1.5f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(11.99f, 16.5f)
                lineToRelative(3.75f, 3.75f)
                moveToRelative(0f, 0f)
                lineToRelative(3.75f, -3.75f)
                moveToRelative(-3.75f, 3.75f)
                verticalLineTo(3.75f)
                horizontalLineTo(4.49f)
            }
        }.build()
        return _ArrowTurnRightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightDown: ImageVector? = null
