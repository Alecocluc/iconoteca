package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Credits: ImageVector
    get() {
        if (_Credits != null) {
            return _Credits!!
        }
        _Credits = ImageVector.Builder(
            name = "Credits",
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
                moveTo(3f, 14f)
                arcToRelative(6f, 2f, 0f, true, false, 12f, 0f)
                arcToRelative(6f, 2f, 0f, true, false, -12f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 14f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.105f, 2.686f, 2f, 6f, 2f)
                reflectiveCurveToRelative(6f, -0.895f, 6f, -2f)
                verticalLineToRelative(-5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 5f)
                arcToRelative(6f, 2f, 0f, true, false, 12f, 0f)
                arcToRelative(6f, 2f, 0f, true, false, -12f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 5f)
                verticalLineToRelative(3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(18.365f, 11.656f)
                curveToRelative(1.59f, -0.36f, 2.635f, -0.966f, 2.635f, -1.656f)
                verticalLineToRelative(-5f)
            }
        }.build()
        return _Credits!!
    }

@Suppress("ObjectPropertyName")
private var _Credits: ImageVector? = null
