package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 160f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(180f)
                arcTo(20f, 20f, 0f, false, false, 208f, 160f)
                close()
                moveToRelative(-4f, 36f)
                horizontalLineTo(52f)
                verticalLineTo(184f)
                horizontalLineTo(204f)
                close()
                moveTo(48.27f, 144f)
                horizontalLineTo(207.73f)
                arcToRelative(20.27f, 20.27f, 0f, false, false, 14.61f, -34.3f)
                lineTo(148.58f, 32.78f)
                arcToRelative(28.51f, 28.51f, 0f, false, false, -41.16f, 0f)
                lineTo(33.66f, 109.7f)
                arcTo(20.27f, 20.27f, 0f, false, false, 48.27f, 144f)
                close()
                moveToRelative(76.48f, -94.61f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 6.5f, 0f)
                lineTo(199f, 120f)
                horizontalLineTo(57f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
