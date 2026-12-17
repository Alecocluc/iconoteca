package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ForkKnife: ImageVector
    get() {
        if (_ForkKnife != null) {
            return _ForkKnife!!
        }
        _ForkKnife = ImageVector.Builder(
            name = "ForkKnife",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76f, 88f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveTo(212f, 40f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                arcToRelative(264.27f, 264.27f, 0f, false, true, 7.11f, -55.94f)
                curveToRelative(9.47f, -39.22f, 27.21f, -65.41f, 51.31f, -75.74f)
                arcTo(4f, 4f, 0f, false, true, 212f, 40f)
                close()
                moveToRelative(-8f, 6.46f)
                curveTo(162.25f, 70.33f, 156.81f, 145.75f, 156.1f, 164f)
                horizontalLineTo(204f)
                close()
                moveToRelative(-88f, -7.12f)
                arcToRelative(4f, 4f, 0f, false, false, -7.9f, 1.32f)
                lineToRelative(8f, 47.66f)
                arcToRelative(36f, 36f, 0f, false, true, -72f, 0f)
                lineToRelative(8f, -47.66f)
                arcToRelative(4f, 4f, 0f, false, false, -7.9f, -1.32f)
                lineToRelative(-8f, 48f)
                arcTo(4.89f, 4.89f, 0f, false, false, 36f, 88f)
                arcToRelative(44.06f, 44.06f, 0f, false, false, 40f, 43.81f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(131.81f)
                arcTo(44.06f, 44.06f, 0f, false, false, 124f, 88f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, 0f, -0.66f)
                close()
            }
        }.build()
        return _ForkKnife!!
    }

@Suppress("ObjectPropertyName")
private var _ForkKnife: ImageVector? = null
