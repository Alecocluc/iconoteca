package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareHintHexagon12: ImageVector
    get() {
        if (_SquareHintHexagon12 != null) {
            return _SquareHintHexagon12!!
        }
        _SquareHintHexagon12 = ImageVector.Builder(
            name = "SquareHintHexagon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveTo(10f, 2.67f, 9.33f, 2f, 8.5f, 2f)
                close()
                moveTo(3f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                close()
                moveTo(5.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-0.66f, -3f)
                lineToRelative(0.58f, -1f)
                horizontalLineToRelative(1.16f)
                lineToRelative(0.58f, 1f)
                lineToRelative(-0.58f, 1f)
                horizontalLineTo(5.42f)
                lineToRelative(-0.58f, -1f)
                close()
                moveToRelative(0.44f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.37f)
                lineTo(3.9f, 5.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.76f)
                lineToRelative(0.73f, 1.24f)
                curveToRelative(0.13f, 0.24f, 0.38f, 0.38f, 0.65f, 0.38f)
                horizontalLineToRelative(1.45f)
                curveToRelative(0.26f, 0f, 0.51f, -0.14f, 0.64f, -0.38f)
                lineToRelative(0.73f, -1.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -0.76f)
                lineToRelative(-0.73f, -1.25f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.73f, 4f)
                horizontalLineTo(5.28f)
                close()
            }
        }.build()
        return _SquareHintHexagon12!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHintHexagon12: ImageVector? = null
