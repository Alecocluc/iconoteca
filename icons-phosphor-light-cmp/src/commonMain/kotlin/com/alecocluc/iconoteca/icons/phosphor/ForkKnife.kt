package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ForkKnife: ImageVector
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
                moveTo(74f, 88f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveTo(214f, 40f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(174f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                curveToRelative(0f, -4.41f, 0.68f, -108.25f, 59.64f, -133.51f)
                arcTo(6f, 6f, 0f, false, true, 214f, 40f)
                close()
                moveTo(202f, 50f)
                curveToRelative(-36.79f, 24.29f, -42.82f, 91.48f, -43.81f, 112f)
                horizontalLineTo(202f)
                close()
                moveTo(117.92f, 39f)
                arcToRelative(6f, 6f, 0f, true, false, -11.84f, 2f)
                lineTo(114f, 88.48f)
                arcToRelative(34f, 34f, 0f, false, true, -68f, 0f)
                lineTo(53.92f, 41f)
                arcToRelative(6f, 6f, 0f, false, false, -11.84f, -2f)
                lineToRelative(-8f, 48f)
                arcTo(6.61f, 6.61f, 0f, false, false, 34f, 88f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, 40f, 45.6f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(133.6f)
                arcTo(46.06f, 46.06f, 0f, false, false, 126f, 88f)
                arcToRelative(6.61f, 6.61f, 0f, false, false, -0.08f, -1f)
                close()
            }
        }.build()
        return _ForkKnife!!
    }

@Suppress("ObjectPropertyName")
private var _ForkKnife: ImageVector? = null
