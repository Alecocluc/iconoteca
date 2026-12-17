package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qwik: ImageVector
    get() {
        if (_Qwik != null) {
            return _Qwik!!
        }
        _Qwik = ImageVector.Builder(
            name = "Qwik",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5469f, 0f)
                arcToRelative(2.957f, 2.957f, 0f, false, false, -2.5606f, 1.4785f)
                lineTo(0.5332f, 9.1915f)
                arcToRelative(2.957f, 2.957f, 0f, false, false, 0f, 2.957f)
                lineToRelative(4.4531f, 7.7128f)
                arcTo(2.955f, 2.955f, 0f, false, false, 7.547f, 21.338f)
                horizontalLineTo(12f)
                lineToRelative(8.5938f, 2.6484f)
                curveToRelative(0.2409f, 0.0742f, 0.4512f, -0.1782f, 0.3359f, -0.4023f)
                lineToRelative(-1.916f, -3.7227f)
                lineToRelative(4.4531f, -7.7129f)
                arcToRelative(2.957f, 2.957f, 0f, false, false, 0f, -2.957f)
                lineToRelative(-4.4531f, -7.7129f)
                arcTo(2.957f, 2.957f, 0f, false, false, 16.453f, 0f)
                close()
                moveToRelative(0f, 0.7656f)
                lineTo(17.7324f, 10.67f)
                lineToRelative(-1.8965f, 1.8985f)
                lineToRelative(0.5782f, 7.5332f)
                lineTo(6.2676f, 10.67f)
                lineToRelative(2.371f, -2.373f)
                close()
            }
        }.build()
        return _Qwik!!
    }

@Suppress("ObjectPropertyName")
private var _Qwik: ImageVector? = null
