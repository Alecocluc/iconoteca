package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareHintHexagon20: ImageVector
    get() {
        if (_SquareHintHexagon20 != null) {
            return _SquareHintHexagon20!!
        }
        _SquareHintHexagon20 = ImageVector.Builder(
            name = "SquareHintHexagon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                close()
                moveTo(17f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                close()
                moveToRelative(-3f, 11f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(-11f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                close()
                moveToRelative(0.5f, -6f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 9f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(16f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9f)
                close()
                moveTo(9f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9f)
                close()
                moveToRelative(-0.5f, 13.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-0.3f, -9.37f)
                arcTo(0.25f, 0.25f, 0f, false, true, 8.42f, 7f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.09f, 0f, 0.17f, 0.05f, 0.21f, 0.13f)
                lineToRelative(1.59f, 2.75f)
                curveToRelative(0.04f, 0.07f, 0.04f, 0.17f, 0f, 0.24f)
                lineToRelative(-1.59f, 2.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.21f, 0.13f)
                horizontalLineTo(8.42f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.22f, -0.13f)
                lineToRelative(-1.59f, -2.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0f, -0.24f)
                lineTo(8.2f, 7.13f)
                close()
                moveTo(8.42f, 6f)
                curveToRelative(-0.45f, 0f, -0.86f, 0.24f, -1.09f, 0.63f)
                lineTo(5.75f, 9.38f)
                curveToRelative(-0.23f, 0.38f, -0.23f, 0.86f, 0f, 1.24f)
                lineToRelative(1.58f, 2.75f)
                curveToRelative(0.23f, 0.4f, 0.64f, 0.63f, 1.09f, 0.63f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.44f, 0f, 0.86f, -0.24f, 1.08f, -0.63f)
                lineToRelative(1.58f, -2.75f)
                curveToRelative(0.23f, -0.38f, 0.23f, -0.86f, 0f, -1.24f)
                lineToRelative(-1.58f, -2.75f)
                arcTo(1.25f, 1.25f, 0f, false, false, 11.59f, 6f)
                horizontalLineTo(8.42f)
                close()
            }
        }.build()
        return _SquareHintHexagon20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHintHexagon20: ImageVector? = null
