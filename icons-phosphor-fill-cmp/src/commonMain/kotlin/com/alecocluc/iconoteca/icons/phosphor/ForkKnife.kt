package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ForkKnife: ImageVector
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
                moveTo(216f, 40f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(268.75f, 268.75f, 0f, false, true, 7.22f, -56.88f)
                curveToRelative(9.78f, -40.49f, 28.32f, -67.63f, 53.63f, -78.47f)
                arcTo(8f, 8f, 0f, false, true, 216f, 40f)
                close()
                moveToRelative(-96.11f, -1.31f)
                arcToRelative(8f, 8f, 0f, true, false, -15.78f, 2.63f)
                lineTo(111.89f, 88f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(48.11f)
                lineToRelative(7.78f, -46.68f)
                arcToRelative(8f, 8f, 0f, true, false, -15.78f, -2.63f)
                lineToRelative(-8f, 48f)
                arcTo(8.17f, 8.17f, 0f, false, false, 32f, 88f)
                arcToRelative(48.07f, 48.07f, 0f, false, false, 40f, 47.32f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(135.32f)
                arcTo(48.07f, 48.07f, 0f, false, false, 128f, 88f)
                arcToRelative(8.17f, 8.17f, 0f, false, false, -0.11f, -1.31f)
                close()
            }
        }.build()
        return _ForkKnife!!
    }

@Suppress("ObjectPropertyName")
private var _ForkKnife: ImageVector? = null
