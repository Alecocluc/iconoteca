package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Scales24: ImageVector
    get() {
        if (_Scales24 != null) {
            return _Scales24!!
        }
        _Scales24 = ImageVector.Builder(
            name = "Scales24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.04f)
                lineToRelative(-2.73f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, 0.28f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                curveToRelative(0f, -0.1f, -0.02f, -0.2f, -0.06f, -0.28f)
                lineTo(6.21f, 4.5f)
                horizontalLineToRelative(5.04f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-12f)
                horizontalLineToRelative(5.04f)
                lineToRelative(-2.73f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, 0.28f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                curveToRelative(0f, -0.1f, -0.02f, -0.2f, -0.06f, -0.28f)
                lineTo(19.21f, 4.5f)
                horizontalLineToRelative(1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveTo(5.5f, 6.74f)
                lineToRelative(1.63f, 4.01f)
                horizontalLineTo(3.87f)
                lineTo(5.5f, 6.74f)
                close()
                moveToRelative(11.37f, 4.01f)
                lineToRelative(1.63f, -4.01f)
                lineToRelative(1.63f, 4.01f)
                horizontalLineToRelative(-3.26f)
                close()
            }
        }.build()
        return _Scales24!!
    }

@Suppress("ObjectPropertyName")
private var _Scales24: ImageVector? = null
