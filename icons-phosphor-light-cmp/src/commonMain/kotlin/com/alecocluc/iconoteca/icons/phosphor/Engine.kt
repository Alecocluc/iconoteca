package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Engine: ImageVector
    get() {
        if (_Engine != null) {
            return _Engine!!
        }
        _Engine = ImageVector.Builder(
            name = "Engine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 106f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(26f)
                horizontalLineTo(222f)
                verticalLineTo(120f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(195.31f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -0.58f)
                lineTo(158.58f, 70.1f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -9.89f, -4.1f)
                horizontalLineTo(126f)
                verticalLineTo(46f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(26f)
                verticalLineTo(66f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 80f)
                verticalLineToRelative(58f)
                horizontalLineTo(14f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(150f)
                horizontalLineTo(34f)
                verticalLineToRelative(22.69f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 4.1f, 9.89f)
                lineTo(73.42f, 217.9f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 9.89f, 4.1f)
                horizontalLineToRelative(65.38f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 9.89f, -4.1f)
                lineToRelative(35.32f, -35.32f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, -0.58f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(150f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 248f, 106f)
                close()
                moveToRelative(-38f, 62f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(195.31f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -9.89f, 4.1f)
                lineTo(150.1f, 209.42f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.58f)
                horizontalLineTo(83.31f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -0.58f)
                lineTo(46.58f, 174.1f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, -1.41f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(148.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.58f)
                lineToRelative(35.32f, 35.32f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 9.89f, 4.1f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Engine!!
    }

@Suppress("ObjectPropertyName")
private var _Engine: ImageVector? = null
