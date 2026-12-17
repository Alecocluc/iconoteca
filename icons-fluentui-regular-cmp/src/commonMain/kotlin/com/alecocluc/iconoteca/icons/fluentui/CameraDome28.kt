package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraDome28: ImageVector
    get() {
        if (_CameraDome28 != null) {
            return _CameraDome28!!
        }
        _CameraDome28 = ImageVector.Builder(
            name = "CameraDome28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 16.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-10f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveToRelative(6.5f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveTo(3.75f, 3f)
                curveTo(2.78f, 3f, 2f, 3.78f, 2f, 4.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.7f, 0.4f, 1.3f, 1f, 1.58f)
                verticalLineTo(15f)
                arcToRelative(11f, 11f, 0f, false, false, 22f, 0f)
                verticalLineTo(7.83f)
                curveToRelative(0.6f, -0.28f, 1f, -0.88f, 1f, -1.58f)
                verticalLineToRelative(-1.5f)
                curveTo(26f, 3.78f, 25.22f, 3f, 24.25f, 3f)
                horizontalLineTo(3.75f)
                close()
                moveTo(23.5f, 8f)
                verticalLineToRelative(7f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, -19f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(19f)
                close()
                moveToRelative(0.75f, -1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(20.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                close()
            }
        }.build()
        return _CameraDome28!!
    }

@Suppress("ObjectPropertyName")
private var _CameraDome28: ImageVector? = null
