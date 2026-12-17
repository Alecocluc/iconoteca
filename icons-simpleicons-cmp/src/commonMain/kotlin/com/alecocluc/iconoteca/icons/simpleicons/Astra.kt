package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Astra: ImageVector
    get() {
        if (_Astra != null) {
            return _Astra!!
        }
        _Astra = ImageVector.Builder(
            name = "Astra",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                moveToRelative(-0.1452f, 5.3226f)
                lineToRelative(1.4517f, 2.9032f)
                curveToRelative(-1.6452f, 3.3194f, -3.2904f, 6.6484f, -4.9355f, 9.9677f)
                horizontalLineTo(5.758f)
                curveToRelative(2.0323f, -4.287f, 4.0646f, -8.5838f, 6.0968f, -12.871f)
                moveToRelative(2.7097f, 5.3226f)
                curveToRelative(1.229f, 2.516f, 2.4484f, 5.0322f, 3.6774f, 7.5483f)
                horizontalLineToRelative(-2.8064f)
                curveToRelative(-0.3194f, -0.7451f, -0.6484f, -1.4806f, -0.9678f, -2.2258f)
                horizontalLineTo(12f)
                lineToRelative(0.0484f, -0.0967f)
                curveToRelative(0.842f, -1.742f, 1.6742f, -3.4839f, 2.5161f, -5.2258f)
            }
        }.build()
        return _Astra!!
    }

@Suppress("ObjectPropertyName")
private var _Astra: ImageVector? = null
