package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Martini: ImageVector
    get() {
        if (_Martini != null) {
            return _Martini!!
        }
        _Martini = ImageVector.Builder(
            name = "Martini",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.09f, 35.41f)
                arcTo(12f, 12f, 0f, false, false, 232f, 28f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, 20.49f)
                lineTo(116f, 149f)
                verticalLineToRelative(55f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(149f)
                lineTo(240.48f, 48.49f)
                arcTo(12f, 12f, 0f, false, false, 243.09f, 35.41f)
                close()
                moveTo(203f, 52f)
                lineTo(191f, 64f)
                horizontalLineTo(65f)
                lineTo(53f, 52f)
                close()
                moveToRelative(-75f, 75f)
                lineTo(89f, 88f)
                horizontalLineTo(167f)
                close()
            }
        }.build()
        return _Martini!!
    }

@Suppress("ObjectPropertyName")
private var _Martini: ImageVector? = null
