package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowInprivateAccount20: ImageVector
    get() {
        if (_WindowInprivateAccount20 != null) {
            return _WindowInprivateAccount20!!
        }
        _WindowInprivateAccount20 = ImageVector.Builder(
            name = "WindowInprivateAccount20",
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
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(12f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.45f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.86f, 0.86f)
                curveToRelative(-0.4f, 0.45f, -0.69f, 1.08f, -0.69f, 1.76f)
                verticalLineToRelative(0.32f)
                curveToRelative(0f, 0.37f, 0.06f, 0.73f, 0.16f, 1.06f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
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
                moveToRelative(-2.45f, 1f)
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
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.12f, -0.53f)
                horizontalLineToRelative(-4.9f)
                close()
            }
        }.build()
        return _WindowInprivateAccount20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowInprivateAccount20: ImageVector? = null
