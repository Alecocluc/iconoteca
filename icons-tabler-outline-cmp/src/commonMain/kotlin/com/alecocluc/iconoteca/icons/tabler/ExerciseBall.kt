package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.ExerciseBall: ImageVector
    get() {
        if (_ExerciseBall != null) {
            return _ExerciseBall!!
        }
        _ExerciseBall = ImageVector.Builder(
            name = "ExerciseBall",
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
                moveTo(5.59f, 18.31f)
                arcToRelative(15.57f, 15.57f, 0f, false, true, 4.51f, -9.21f)
                arcToRelative(15.9f, 15.9f, 0f, false, true, 7.43f, -4.19f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(11.55f, 21f)
                arcToRelative(9.34f, 9.34f, 0f, false, true, 2.79f, -7.65f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 6.54f, -2.85f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, true, false, 18f, 0f)
                arcToRelative(9f, 9f, 0f, true, false, -18f, 0f)
            }
        }.build()
        return _ExerciseBall!!
    }

@Suppress("ObjectPropertyName")
private var _ExerciseBall: ImageVector? = null
