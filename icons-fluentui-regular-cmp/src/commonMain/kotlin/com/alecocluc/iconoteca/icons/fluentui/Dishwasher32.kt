package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dishwasher32: ImageVector
    get() {
        if (_Dishwasher32 != null) {
            return _Dishwasher32!!
        }
        _Dishwasher32 = ImageVector.Builder(
            name = "Dishwasher32",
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
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-14f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(13f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(24f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(22f)
                verticalLineTo(7.5f)
                close()
                moveTo(11.5f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(16f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(3f, 15f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3.25f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.5f, 4.39f)
                verticalLineTo(28f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-4.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.5f, -4.39f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _Dishwasher32!!
    }

@Suppress("ObjectPropertyName")
private var _Dishwasher32: ImageVector? = null
