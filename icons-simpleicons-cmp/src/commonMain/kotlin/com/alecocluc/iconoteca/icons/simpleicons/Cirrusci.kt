package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cirrusci: ImageVector
    get() {
        if (_Cirrusci != null) {
            return _Cirrusci!!
        }
        _Cirrusci = ImageVector.Builder(
            name = "Cirrusci",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.422f, 0.453f)
                arcToRelative(1.113f, 1.113f, 0f, false, false, -1.113f, 1.115f)
                arcToRelative(1.113f, 1.113f, 0f, false, false, 1.112f, 1.114f)
                curveToRelative(1.31f, 0f, 2.35f, 1.042f, 2.35f, 2.363f)
                curveToRelative(0f, 1.32f, -1.04f, 2.363f, -2.35f, 2.363f)
                horizontalLineTo(1.112f)
                arcTo(1.113f, 1.113f, 0f, false, false, 0f, 8.52f)
                arcToRelative(1.113f, 1.113f, 0f, false, false, 1.113f, 1.117f)
                horizontalLineToRelative(18.31f)
                curveToRelative(1.308f, 0f, 2.35f, 1.042f, 2.35f, 2.363f)
                curveToRelative(0f, 1.32f, -1.042f, 2.363f, -2.35f, 2.363f)
                horizontalLineTo(1.112f)
                arcTo(1.113f, 1.113f, 0f, false, false, 0f, 15.48f)
                arcToRelative(1.113f, 1.113f, 0f, false, false, 1.113f, 1.112f)
                horizontalLineToRelative(18.31f)
                curveToRelative(1.308f, 0f, 2.35f, 1.042f, 2.35f, 2.363f)
                curveToRelative(0f, 1.32f, -1.042f, 2.363f, -2.35f, 2.363f)
                horizontalLineTo(1.112f)
                arcTo(1.113f, 1.113f, 0f, false, false, 0f, 22.432f)
                arcToRelative(1.113f, 1.113f, 0f, false, false, 1.113f, 1.115f)
                horizontalLineToRelative(18.31f)
                arcToRelative(1.113f, 1.113f, 0f, false, false, 0.206f, -0.022f)
                curveToRelative(2.42f, -0.112f, 4.37f, -2.12f, 4.37f, -4.57f)
                curveToRelative(0f, -1.393f, -0.642f, -2.634f, -1.63f, -3.478f)
                curveTo(23.356f, 14.632f, 24f, 13.393f, 24f, 12f)
                curveToRelative(0f, -1.393f, -0.643f, -2.632f, -1.63f, -3.477f)
                curveTo(23.357f, 7.68f, 24f, 6.438f, 24f, 5.045f)
                curveToRelative(0f, -2.52f, -2.06f, -4.592f, -4.578f, -4.592f)
                close()
            }
        }.build()
        return _Cirrusci!!
    }

@Suppress("ObjectPropertyName")
private var _Cirrusci: ImageVector? = null
