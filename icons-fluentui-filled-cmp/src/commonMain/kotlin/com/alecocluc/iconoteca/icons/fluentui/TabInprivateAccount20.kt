package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabInprivateAccount20: ImageVector
    get() {
        if (_TabInprivateAccount20 != null) {
            return _TabInprivateAccount20!!
        }
        _TabInprivateAccount20 = ImageVector.Builder(
            name = "TabInprivateAccount20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(2.13f)
                curveToRelative(-0.44f, -0.3f, -0.95f, -0.52f, -1.5f, -0.6f)
                verticalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(0.44f)
                curveToRelative(0f, 0.37f, 0.06f, 0.73f, 0.16f, 1.06f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(15.57f, 9.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.12f, -0.53f)
                horizontalLineToRelative(-4.9f)
                curveToRelative(-0.46f, 0f, -0.86f, 0.24f, -1.12f, 0.53f)
                curveToRelative(-0.26f, 0.29f, -0.43f, 0.69f, -0.43f, 1.09f)
                verticalLineToRelative(0.32f)
                curveToRelative(0f, 1.63f, 1.63f, 3.06f, 4f, 3.06f)
                curveToRelative(1.24f, 0f, 2.28f, -0.4f, 2.99f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.76f)
                curveToRelative(0.15f, -0.32f, 0.23f, -0.65f, 0.24f, -1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.87f)
                arcToRelative(1.78f, 1.78f, 0f, false, false, -0.3f, -0.47f)
                close()
                moveTo(15f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2f, -4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.45f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, 0f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                curveToRelative(-0.46f, 0.6f, -1.18f, 1f, -2f, 1f)
                close()
            }
        }.build()
        return _TabInprivateAccount20!!
    }

@Suppress("ObjectPropertyName")
private var _TabInprivateAccount20: ImageVector? = null
