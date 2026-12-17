package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Chalkboard: ImageVector
    get() {
        if (_Chalkboard != null) {
            return _Chalkboard!!
        }
        _Chalkboard = ImageVector.Builder(
            name = "Chalkboard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 194f)
                horizontalLineTo(230f)
                verticalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(194f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(38f, 56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(194f)
                horizontalLineTo(198f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(26f)
                horizontalLineTo(70f)
                verticalLineTo(86f)
                horizontalLineTo(186f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(194f)
                horizontalLineTo(38f)
                close()
                moveTo(186f, 194f)
                horizontalLineTo(126f)
                verticalLineTo(174f)
                horizontalLineToRelative(60f)
                close()
            }
        }.build()
        return _Chalkboard!!
    }

@Suppress("ObjectPropertyName")
private var _Chalkboard: ImageVector? = null
