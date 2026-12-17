package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tent: ImageVector
    get() {
        if (_Tent != null) {
            return _Tent!!
        }
        _Tent = ImageVector.Builder(
            name = "Tent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.66f, 198.38f)
                lineToRelative(-64f, -144f)
                arcTo(4f, 4f, 0f, false, false, 184f, 52f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -3.63f, 2.35f)
                reflectiveCurveToRelative(0f, 0f, 0f, 0f)
                lineToRelative(0f, 0.06f)
                horizontalLineToRelative(0f)
                lineToRelative(-64f, 143.93f)
                arcTo(4f, 4f, 0f, false, false, 8f, 204f)
                horizontalLineTo(248f)
                arcToRelative(4f, 4f, 0f, false, false, 3.66f, -5.62f)
                close()
                moveTo(68f, 74.85f)
                verticalLineTo(196f)
                horizontalLineTo(14.16f)
                close()
                moveTo(76f, 196f)
                verticalLineTo(74.85f)
                lineTo(129.84f, 196f)
                close()
                moveToRelative(62.6f, 0f)
                lineTo(78.16f, 60f)
                horizontalLineTo(181.4f)
                lineToRelative(60.44f, 136f)
                close()
            }
        }.build()
        return _Tent!!
    }

@Suppress("ObjectPropertyName")
private var _Tent: ImageVector? = null
