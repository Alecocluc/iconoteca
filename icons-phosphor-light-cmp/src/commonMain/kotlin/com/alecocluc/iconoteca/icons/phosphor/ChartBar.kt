package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartBar: ImageVector
    get() {
        if (_ChartBar != null) {
            return _ChartBar!!
        }
        _ChartBar = ImageVector.Builder(
            name = "ChartBar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 202f)
                horizontalLineTo(214f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(82f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(42f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(66f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(158f, 46f)
                horizontalLineToRelative(44f)
                verticalLineTo(202f)
                horizontalLineTo(158f)
                close()
                moveTo(102f, 94f)
                horizontalLineToRelative(44f)
                verticalLineTo(202f)
                horizontalLineTo(102f)
                close()
                moveTo(54f, 142f)
                horizontalLineTo(90f)
                verticalLineToRelative(60f)
                horizontalLineTo(54f)
                close()
            }
        }.build()
        return _ChartBar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBar: ImageVector? = null
