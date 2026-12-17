package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.SquareArrowForward32: ImageVector
    get() {
        if (_SquareArrowForward32 != null) {
            return _SquareArrowForward32!!
        }
        _SquareArrowForward32 = ImageVector.Builder(
            name = "SquareArrowForward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(8.77f)
                arcToRelative(9.06f, 9.06f, 0f, false, false, -1f, -0.9f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(7.88f)
                curveToRelative(0.27f, 0.36f, 0.57f, 0.69f, 0.9f, 1f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(22.5f, 30f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveToRelative(1.22f, -10.22f)
                lineTo(24.94f, 21f)
                horizontalLineToRelative(-2.69f)
                arcTo(4.25f, 4.25f, 0f, false, false, 18f, 25.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                close()
            }
        }.build()
        return _SquareArrowForward32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareArrowForward32: ImageVector? = null
