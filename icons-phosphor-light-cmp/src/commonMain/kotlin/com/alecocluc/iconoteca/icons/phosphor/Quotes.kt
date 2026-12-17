package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Quotes: ImageVector
    get() {
        if (_Quotes != null) {
            return _Quotes!!
        }
        _Quotes = ImageVector.Builder(
            name = "Quotes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 58f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 72f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(62f)
                verticalLineToRelative(10f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, 46f, -46f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 100f, 58f)
                close()
                moveToRelative(2f, 80f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(60f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(216f, 58f)
                horizontalLineTo(156f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(62f)
                verticalLineToRelative(10f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, 46f, -46f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 216f, 58f)
                close()
                moveToRelative(2f, 80f)
                horizontalLineTo(156f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(60f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Quotes!!
    }

@Suppress("ObjectPropertyName")
private var _Quotes: ImageVector? = null
