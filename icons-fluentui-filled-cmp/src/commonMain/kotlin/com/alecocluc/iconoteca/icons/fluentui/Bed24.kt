package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bed24: ImageVector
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
                moveTo(19.25f, 11f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 13.58f)
                verticalLineToRelative(6.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(18f)
                horizontalLineToRelative(-17f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-6.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.58f, -2.74f)
                lineToRelative(0.17f, -0.01f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(6.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 6.58f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-0.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, -0.87f)
                lineTo(16f, 9f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, -0.87f)
                lineTo(10f, 9f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(10f)
                horizontalLineTo(4f)
                verticalLineTo(6.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.58f, -2.74f)
                lineTo(6.75f, 4f)
                close()
            }
        }.build()
        return _Bed24!!
    }

@Suppress("ObjectPropertyName")
private var _Bed24: ImageVector? = null
