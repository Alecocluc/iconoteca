package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ImagesSquare: ImageVector
    get() {
        if (_ImagesSquare != null) {
            return _ImagesSquare!!
        }
        _ImagesSquare = ImageVector.Builder(
            name = "ImagesSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 66f, 48f)
                verticalLineTo(66f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 80f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(190f)
                horizontalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(78f, 48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(74.2f)
                lineToRelative(-20.1f, -20.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(94.2f, 178f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(178f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(66f)
                verticalLineToRelative(98f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(98f)
                close()
                moveToRelative(30f, -30f)
                horizontalLineTo(111.17f)
                lineToRelative(67.41f, -67.41f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineTo(210f, 139.17f)
                verticalLineTo(176f)
                arcTo(2f, 2f, 0f, false, true, 208f, 178f)
                close()
                moveToRelative(-88f, -68f)
                arcTo(22f, 22f, 0f, true, false, 98f, 88f)
                arcTo(22f, 22f, 0f, false, false, 120f, 110f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 120f, 78f)
                close()
            }
        }.build()
        return _ImagesSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImagesSquare: ImageVector? = null
