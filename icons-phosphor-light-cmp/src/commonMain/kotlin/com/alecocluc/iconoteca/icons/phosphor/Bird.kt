package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bird: ImageVector
    get() {
        if (_Bird != null) {
            return _Bird!!
        }
        _Bird = ImageVector.Builder(
            name = "Bird",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 68f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 68f)
                close()
                moveToRelative(-50.16f, 63.39f)
                arcToRelative(6f, 6f, 0f, false, false, -8.45f, 0.77f)
                lineToRelative(-40f, 48f)
                arcToRelative(6f, 6f, 0f, true, false, 9.22f, 7.68f)
                lineToRelative(40f, -48f)
                arcTo(6f, 6f, 0f, false, false, 123.84f, 131.39f)
                close()
                moveTo(238f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, -2.67f, 5f)
                lineTo(214f, 99.21f)
                verticalLineTo(120f)
                arcTo(102.12f, 102.12f, 0f, false, true, 112f, 222f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, -4.69f, -9.75f)
                lineTo(98f, 93.9f)
                verticalLineTo(76f)
                arcTo(58f, 58f, 0f, false, true, 211.51f, 59.13f)
                lineTo(235.33f, 75f)
                arcTo(6f, 6f, 0f, false, true, 238f, 80f)
                close()
                moveToRelative(-16.82f, 0f)
                lineTo(203f, 67.88f)
                arcToRelative(6f, 6f, 0f, false, true, -2.47f, -3.48f)
                arcTo(46f, 46f, 0f, false, false, 110f, 76f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -1.31f, 3.75f)
                lineTo(20.48f, 210f)
                horizontalLineTo(112f)
                arcToRelative(90.1f, 90.1f, 0f, false, false, 90f, -90f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 2.67f, -5f)
                close()
            }
        }.build()
        return _Bird!!
    }

@Suppress("ObjectPropertyName")
private var _Bird: ImageVector? = null
