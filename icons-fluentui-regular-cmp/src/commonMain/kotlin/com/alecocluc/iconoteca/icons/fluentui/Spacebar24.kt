package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Spacebar24: ImageVector
    get() {
        if (_Spacebar24 != null) {
            return _Spacebar24!!
        }
        _Spacebar24 = ImageVector.Builder(
            name = "Spacebar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 11f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(3.75f)
                arcTo(0.25f, 0.25f, 0f, false, true, 3.5f, 13f)
                verticalLineToRelative(-2f)
                arcTo(0.75f, 0.75f, 0f, false, false, 2f, 11f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
            }
        }.build()
        return _Spacebar24!!
    }

@Suppress("ObjectPropertyName")
private var _Spacebar24: ImageVector? = null
