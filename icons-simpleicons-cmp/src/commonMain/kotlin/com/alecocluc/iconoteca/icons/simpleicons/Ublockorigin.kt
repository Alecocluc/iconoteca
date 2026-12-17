package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ublockorigin: ImageVector
    get() {
        if (_Ublockorigin != null) {
            return _Ublockorigin!!
        }
        _Ublockorigin = ImageVector.Builder(
            name = "Ublockorigin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(7.502f, 3f, 6.002f, 3f, 1.5f, 3f)
                curveToRelative(0f, 15.002f, 0f, 15.002f, 10.5f, 21f)
                curveToRelative(10.5f, -5.998f, 10.5f, -5.998f, 10.5f, -21f)
                curveToRelative(-4.498f, 0f, -5.998f, 0f, -10.5f, -3f)
                close()
                moveTo(5.956f, 7.472f)
                horizontalLineToRelative(1.512f)
                verticalLineToRelative(4.536f)
                curveToRelative(0f, 1.322f, 0.19f, 1.508f, 1.512f, 1.508f)
                curveToRelative(1.323f, 0f, 1.512f, -0.19f, 1.512f, -1.512f)
                verticalLineTo(7.472f)
                horizontalLineTo(12f)
                verticalLineToRelative(0.767f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 2.268f, -0.767f)
                arcToRelative(3.79f, 3.79f, 0f, false, true, 3.776f, 3.78f)
                arcToRelative(3.79f, 3.79f, 0f, false, true, -3.78f, 3.775f)
                arcToRelative(3.765f, 3.764f, 0f, false, true, -2.684f, -1.133f)
                curveToRelative(-0.464f, 0.77f, -1.315f, 1.133f, -2.6f, 1.133f)
                curveToRelative(-2.079f, 0f, -3.024f, -0.944f, -3.024f, -3.023f)
                close()
                moveToRelative(8.308f, 1.512f)
                arcTo(2.254f, 2.254f, 0f, false, false, 12f, 11.252f)
                arcToRelative(2.254f, 2.254f, 0f, false, false, 2.268f, 2.264f)
                arcToRelative(2.254f, 2.254f, 0f, false, false, 2.264f, -2.268f)
                arcToRelative(2.254f, 2.254f, 0f, false, false, -2.268f, -2.264f)
                close()
            }
        }.build()
        return _Ublockorigin!!
    }

@Suppress("ObjectPropertyName")
private var _Ublockorigin: ImageVector? = null
