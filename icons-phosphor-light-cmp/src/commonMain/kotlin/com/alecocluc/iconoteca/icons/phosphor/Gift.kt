package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 74f)
                horizontalLineTo(174.74f)
                arcToRelative(46.41f, 46.41f, 0f, false, false, 6f, -4.48f)
                arcToRelative(27.56f, 27.56f, 0f, false, false, 9.22f, -20f)
                arcTo(30.63f, 30.63f, 0f, false, false, 158.5f, 18f)
                arcToRelative(27.56f, 27.56f, 0f, false, false, -20f, 9.22f)
                arcTo(57.1f, 57.1f, 0f, false, false, 128f, 45.76f)
                arcToRelative(57.1f, 57.1f, 0f, false, false, -10.48f, -18.53f)
                arcTo(27.56f, 27.56f, 0f, false, false, 97.5f, 18f)
                arcTo(30.63f, 30.63f, 0f, false, false, 66f, 49.51f)
                arcToRelative(27.56f, 27.56f, 0f, false, false, 9.22f, 20f)
                arcToRelative(45.74f, 45.74f, 0f, false, false, 6f, 4.48f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(66f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(134f)
                horizontalLineToRelative(2f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(14f, 14f, 0f, false, false, 216f, 74f)
                close()
                moveTo(135.77f, 63f)
                curveToRelative(2.25f, -12.12f, 6.29f, -21.75f, 11.69f, -27.85f)
                arcTo(15.68f, 15.68f, 0f, false, true, 158.86f, 30f)
                horizontalLineToRelative(0.55f)
                arcTo(18.6f, 18.6f, 0f, false, true, 178f, 49.14f)
                arcToRelative(15.68f, 15.68f, 0f, false, true, -5.18f, 11.4f)
                curveTo(162.1f, 70f, 143.92f, 72.83f, 134.34f, 73.65f)
                curveTo(134.59f, 70.76f, 135f, 67.08f, 135.77f, 63f)
                close()
                moveTo(83.45f, 35.45f)
                arcTo(18.69f, 18.69f, 0f, false, true, 96.59f, 30f)
                horizontalLineToRelative(0.55f)
                arcToRelative(15.68f, 15.68f, 0f, false, true, 11.4f, 5.18f)
                curveTo(118f, 45.9f, 120.83f, 64.08f, 121.65f, 73.66f)
                curveToRelative(-2.89f, -0.25f, -6.57f, -0.68f, -10.61f, -1.43f)
                curveTo(98.92f, 70f, 89.29f, 65.94f, 83.19f, 60.53f)
                arcTo(15.64f, 15.64f, 0f, false, true, 78f, 49.14f)
                arcTo(18.65f, 18.65f, 0f, false, true, 83.45f, 35.45f)
                close()
                moveTo(38f, 120f)
                verticalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(82f)
                verticalLineToRelative(36f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 120f)
                close()
                moveToRelative(16f, 80f)
                verticalLineTo(134f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(68f)
                horizontalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 54f, 200f)
                close()
                moveToRelative(148f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(134f)
                horizontalLineToRelative(68f)
                close()
                moveToRelative(16f, -80f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(86f)
                horizontalLineToRelative(82f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
