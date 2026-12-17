package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonMoney24: ImageVector
    get() {
        if (_PersonMoney24 != null) {
            return _PersonMoney24!!
        }
        _PersonMoney24 = ImageVector.Builder(
            name = "PersonMoney24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 14f)
                curveToRelative(0.78f, 0f, 1.47f, 0.4f, 1.87f, 1f)
                horizontalLineTo(13.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.16f, 0.02f, 0.32f, 0.04f, 0.47f)
                curveToRelative(-2.93f, -0.18f, -5.13f, -1.25f, -6.53f, -3.2f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.92f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 15.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(10f, 0.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-8f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(1f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(4.25f, -2.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.5f, 0f)
                close()
            }
        }.build()
        return _PersonMoney24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMoney24: ImageVector? = null
