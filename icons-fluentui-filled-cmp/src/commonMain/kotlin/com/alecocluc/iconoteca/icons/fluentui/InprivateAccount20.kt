package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InprivateAccount20: ImageVector
    get() {
        if (_InprivateAccount20 != null) {
            return _InprivateAccount20!!
        }
        _InprivateAccount20 = ImageVector.Builder(
            name = "InprivateAccount20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 3.12f, 6.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.14f, -0.32f, 0.23f, -0.65f, 0.27f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.97f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, -0.26f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.12f)
                arcTo(4f, 4f, 0f, false, false, 10f, 2f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                curveToRelative(1.7f, 0f, 3.28f, -0.32f, 4.52f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(5.84f)
                curveToRelative(0.28f, -0.3f, 0.52f, -0.64f, 0.7f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.9f)
                curveToRelative(0.06f, -0.32f, 0.1f, -0.65f, 0.1f, -1f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.73f)
                arcTo(2f, 2f, 0f, false, false, 15f, 11f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _InprivateAccount20!!
    }

@Suppress("ObjectPropertyName")
private var _InprivateAccount20: ImageVector? = null
