package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartScatter: ImageVector
    get() {
        if (_ChartScatter != null) {
            return _ChartScatter!!
        }
        _ChartScatter = ImageVector.Builder(
            name = "ChartScatter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(202f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 208f)
                close()
                moveToRelative(-98f, -50f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 132f, 158f)
                close()
                moveToRelative(-24f, -56f)
                arcTo(10f, 10f, 0f, true, false, 98f, 92f)
                arcTo(10f, 10f, 0f, false, false, 108f, 102f)
                close()
                moveTo(76f, 174f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 76f, 174f)
                close()
                moveToRelative(96f, -48f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 172f, 126f)
                close()
                moveToRelative(24f, -40f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 86f)
                close()
                moveToRelative(-8f, 68f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 188f, 154f)
                close()
            }
        }.build()
        return _ChartScatter!!
    }

@Suppress("ObjectPropertyName")
private var _ChartScatter: ImageVector? = null
