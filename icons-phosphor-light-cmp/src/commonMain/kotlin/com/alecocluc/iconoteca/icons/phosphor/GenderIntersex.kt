package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GenderIntersex: ImageVector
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
                moveTo(208f, 26f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(25.52f)
                lineToRelative(-30f, 29.94f)
                arcTo(62f, 62f, 0f, true, false, 114f, 173.7f)
                verticalLineTo(194f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(206f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(126f)
                verticalLineTo(173.7f)
                arcToRelative(62f, 62f, 0f, false, false, 45.28f, -96.5f)
                lineTo(202f, 46.48f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 208f, 26f)
                close()
                moveTo(120f, 162f)
                arcToRelative(50f, 50f, 0f, true, true, 50f, -50f)
                arcTo(50.06f, 50.06f, 0f, false, true, 120f, 162f)
                close()
            }
        }.build()
        return _GenderIntersex!!
    }

@Suppress("ObjectPropertyName")
private var _GenderIntersex: ImageVector? = null
