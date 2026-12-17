package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InprivateAccount20: ImageVector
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
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 7.12f, -2.5f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(3.12f)
                arcTo(4f, 4f, 0f, false, true, 6f, 6f)
                close()
                moveToRelative(7.7f, 1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.97f)
                curveToRelative(-0.04f, 0.35f, -0.13f, 0.68f, -0.26f, 1f)
                close()
                moveToRelative(0.27f, -2f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, -0.26f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.97f)
                close()
                moveTo(3f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 10f, 17f)
                horizontalLineToRelative(4.52f)
                curveToRelative(-1.24f, 0.68f, -2.83f, 1f, -4.52f, 1f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                close()
                moveToRelative(7f, 1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(7f)
                curveToRelative(0f, 0.35f, -0.04f, 0.68f, -0.1f, 1f)
                horizontalLineTo(10f)
                close()
                moveToRelative(6.54f, 1f)
                curveToRelative(-0.18f, 0.36f, -0.42f, 0.7f, -0.7f, 1f)
                horizontalLineToRelative(-1.59f)
                horizontalLineToRelative(0.01f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.54f)
                close()
            }
        }.build()
        return _InprivateAccount20!!
    }

@Suppress("ObjectPropertyName")
private var _InprivateAccount20: ImageVector? = null
