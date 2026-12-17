package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Outline.MagnifyingGlassPlus: ImageVector
    get() {
        if (_MagnifyingGlassPlus != null) {
            return _MagnifyingGlassPlus!!
        }
        _MagnifyingGlassPlus = ImageVector.Builder(
            name = "MagnifyingGlassPlus",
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
                moveToRelative(21f, 21f)
                lineToRelative(-5.197f, -5.197f)
                moveToRelative(0f, 0f)
                arcTo(7.5f, 7.5f, 0f, true, false, 5.196f, 5.196f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 10.607f, 10.607f)
                close()
                moveTo(10.5f, 7.5f)
                verticalLineToRelative(6f)
                moveToRelative(3f, -3f)
                horizontalLineToRelative(-6f)
            }
        }.build()
        return _MagnifyingGlassPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassPlus: ImageVector? = null
