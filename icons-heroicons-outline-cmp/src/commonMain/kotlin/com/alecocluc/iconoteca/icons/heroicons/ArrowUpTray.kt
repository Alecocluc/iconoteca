package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Outline.ArrowUpTray: ImageVector
    get() {
        if (_ArrowUpTray != null) {
            return _ArrowUpTray!!
        }
        _ArrowUpTray = ImageVector.Builder(
            name = "ArrowUpTray",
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
                moveTo(3f, 16.5f)
                verticalLineToRelative(2.25f)
                arcTo(2.25f, 2.25f, 0f, false, false, 5.25f, 21f)
                horizontalLineToRelative(13.5f)
                arcTo(2.25f, 2.25f, 0f, false, false, 21f, 18.75f)
                verticalLineTo(16.5f)
                moveToRelative(-13.5f, -9f)
                lineTo(12f, 3f)
                moveToRelative(0f, 0f)
                lineToRelative(4.5f, 4.5f)
                moveTo(12f, 3f)
                verticalLineToRelative(13.5f)
            }
        }.build()
        return _ArrowUpTray!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpTray: ImageVector? = null
