package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bed24: ImageVector
    get() {
        if (_Bed24 != null) {
            return _Bed24!!
        }
        _Bed24 = ImageVector.Builder(
            name = "Bed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 6.58f)
                verticalLineToRelative(3.52f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2f, 2.46f)
                verticalLineToRelative(7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(18f)
                horizontalLineToRelative(-17f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.26f, 0.85f, -2.32f, 2f, -2.65f)
                verticalLineTo(6.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.58f, -2.74f)
                lineTo(6.75f, 4f)
                close()
                moveToRelative(12.5f, 7.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.65f, 0f, -1.18f, 0.5f, -1.24f, 1.12f)
                lineToRelative(-0.01f, 0.13f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.65f, -0.5f, -1.18f, -1.12f, -1.24f)
                lineToRelative(-0.13f, -0.01f)
                close()
                moveToRelative(-2f, -6f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.65f, 0f, -1.18f, 0.5f, -1.24f, 1.12f)
                lineToRelative(-0.01f, 0.13f)
                verticalLineTo(10f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.65f, -0.5f, -1.18f, -1.12f, -1.24f)
                lineToRelative(-0.13f, -0.01f)
                close()
            }
        }.build()
        return _Bed24!!
    }

@Suppress("ObjectPropertyName")
private var _Bed24: ImageVector? = null
