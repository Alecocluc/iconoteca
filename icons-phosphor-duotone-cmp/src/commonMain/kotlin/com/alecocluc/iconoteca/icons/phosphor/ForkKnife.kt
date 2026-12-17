package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ForkKnife: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                verticalLineTo(168f)
                horizontalLineTo(152f)
                reflectiveCurveTo(152f, 64f, 208f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 88f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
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
                moveTo(200f, 53.9f)
                curveToRelative(-32.17f, 24.57f, -38.47f, 84.42f, -39.7f, 106.1f)
                horizontalLineTo(200f)
                close()
                moveTo(119.89f, 38.69f)
                arcToRelative(8f, 8f, 0f, true, false, -15.78f, 2.63f)
                lineTo(112f, 88.63f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                lineToRelative(7.88f, -47.31f)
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
