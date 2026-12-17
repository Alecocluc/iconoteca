package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CodeSimple: ImageVector
    get() {
        if (_CodeSimple != null) {
            return _CodeSimple!!
        }
        _CodeSimple = ImageVector.Builder(
            name = "CodeSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                lineToRelative(-72f, 64f)
                horizontalLineTo(88f)
                lineTo(16f, 128f)
                lineTo(88f, 64f)
                horizontalLineToRelative(80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(93.31f, 70f)
                lineTo(28f, 128f)
                lineToRelative(65.27f, 58f)
                arcToRelative(8f, 8f, 0f, true, true, -10.62f, 12f)
                lineToRelative(-72f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -12f)
                lineToRelative(72f, -64f)
                arcTo(8f, 8f, 0f, true, true, 93.31f, 70f)
                close()
                moveToRelative(152f, 52f)
                lineToRelative(-72f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -10.62f, 12f)
                lineTo(228f, 128f)
                lineToRelative(-65.27f, 58f)
                arcToRelative(8f, 8f, 0f, true, false, 10.62f, 12f)
                lineToRelative(72f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _CodeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CodeSimple: ImageVector? = null
