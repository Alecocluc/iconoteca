package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GenderIntersex: ImageVector
    get() {
        if (_GenderIntersex != null) {
            return _GenderIntersex!!
        }
        _GenderIntersex = ImageVector.Builder(
            name = "GenderIntersex",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(30.34f)
                lineTo(163.55f, 70.79f)
                arcTo(60f, 60f, 0f, true, false, 116f, 171.85f)
                verticalLineTo(196f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(124f)
                verticalLineTo(171.85f)
                arcTo(59.94f, 59.94f, 0f, false, false, 168.68f, 77f)
                lineTo(204f, 41.66f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 208f, 28f)
                close()
                moveTo(120f, 164f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 120f, 164f)
                close()
            }
        }.build()
        return _GenderIntersex!!
    }

@Suppress("ObjectPropertyName")
private var _GenderIntersex: ImageVector? = null
