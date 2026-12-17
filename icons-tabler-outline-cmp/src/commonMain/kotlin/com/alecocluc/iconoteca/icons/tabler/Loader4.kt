package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Loader4: ImageVector
    get() {
        if (_Loader4 != null) {
            return _Loader4!!
        }
        _Loader4 = ImageVector.Builder(
            name = "Loader4",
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
                moveTo(12f, 21f)
                verticalLineToRelative(-3f)
                moveToRelative(6.36f, 0.36f)
                lineToRelative(-2.12f, -2.12f)
                moveToRelative(4.76f, -4.24f)
                horizontalLineToRelative(-3f)
                moveToRelative(0.36f, -6.36f)
                lineToRelative(-2.12f, 2.12f)
                moveToRelative(-4.24f, -4.76f)
                verticalLineToRelative(3f)
                moveToRelative(-6.36f, -0.36f)
                lineToRelative(2.12f, 2.12f)
                moveToRelative(-3.76f, 4.24f)
                horizontalLineToRelative(2f)
                moveToRelative(1f, 4.95f)
                lineToRelative(0.71f, -0.71f)
            }
        }.build()
        return _Loader4!!
    }

@Suppress("ObjectPropertyName")
private var _Loader4: ImageVector? = null
