package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Unpublished: ImageVector
    get() {
        if (_Unpublished != null) {
            return _Unpublished!!
        }
        _Unpublished = ImageVector.Builder(
            name = "Unpublished",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.49f, 20.49f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(1.56f, 1.56f)
                arcToRelative(9.944f, 9.944f, 0f, false, false, -1.59f, 6.7f)
                curveToRelative(0.53f, 4.54f, 4.21f, 8.22f, 8.74f, 8.74f)
                curveToRelative(2.49f, 0.29f, 4.81f, -0.34f, 6.7f, -1.59f)
                lineToRelative(1.56f, 1.56f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.38f, 0.4f, -1.01f, 0.01f, -1.4f)
                close()
                moveToRelative(-10.61f, -4.6f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(0.18f, -0.18f)
                lineTo(12.17f, 15f)
                lineToRelative(-0.88f, 0.88f)
                curveToRelative(-0.39f, 0.4f, -1.02f, 0.4f, -1.41f, 0.01f)
                close()
                moveToRelative(3.71f, -5.13f)
                lineToRelative(-7.1f, -7.1f)
                arcToRelative(9.944f, 9.944f, 0f, false, true, 6.7f, -1.59f)
                curveToRelative(4.54f, 0.53f, 8.22f, 4.21f, 8.74f, 8.74f)
                curveToRelative(0.29f, 2.49f, -0.34f, 4.82f, -1.59f, 6.7f)
                lineTo(15f, 12.17f)
                lineToRelative(1.94f, -1.94f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineToRelative(-1.94f, 1.94f)
                close()
            }
        }.build()
        return _Unpublished!!
    }

@Suppress("ObjectPropertyName")
private var _Unpublished: ImageVector? = null
