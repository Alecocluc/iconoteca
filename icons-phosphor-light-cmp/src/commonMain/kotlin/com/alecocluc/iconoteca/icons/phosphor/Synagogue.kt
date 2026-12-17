package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Synagogue: ImageVector
    get() {
        if (_Synagogue != null) {
            return _Synagogue!!
        }
        _Synagogue = ImageVector.Builder(
            name = "Synagogue",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 58.84f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(58.84f)
                arcTo(22f, 22f, 0f, false, false, 178f, 80f)
                verticalLineToRelative(45.66f)
                lineToRelative(-44f, -25.14f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(28.52f)
                lineTo(78f, 125.66f)
                verticalLineTo(80f)
                arcTo(22f, 22f, 0f, false, false, 62f, 58.84f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(58.84f)
                arcTo(22f, 22f, 0f, false, false, 34f, 80f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(176f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(80f)
                arcTo(22f, 22f, 0f, false, false, 206f, 58.84f)
                close()
                moveTo(200f, 70f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(26f)
                horizontalLineTo(190f)
                verticalLineTo(80f)
                arcTo(10f, 10f, 0f, false, true, 200f, 70f)
                close()
                moveTo(56f, 70f)
                arcTo(10f, 10f, 0f, false, true, 66f, 80f)
                verticalLineToRelative(26f)
                horizontalLineTo(46f)
                verticalLineTo(80f)
                arcTo(10f, 10f, 0f, false, true, 56f, 70f)
                close()
                moveTo(46f, 118f)
                horizontalLineTo(66f)
                verticalLineToRelative(92f)
                horizontalLineTo(46f)
                close()
                moveToRelative(82f, 36f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(34f)
                horizontalLineTo(78f)
                verticalLineTo(139.48f)
                lineToRelative(50f, -28.57f)
                lineToRelative(50f, 28.57f)
                verticalLineTo(210f)
                horizontalLineTo(150f)
                verticalLineTo(176f)
                arcTo(22f, 22f, 0f, false, false, 128f, 154f)
                close()
                moveToRelative(62f, 56f)
                verticalLineTo(118f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(92f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
