package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Desk32: ImageVector
    get() {
        if (_Desk32 != null) {
            return _Desk32!!
        }
        _Desk32 = ImageVector.Builder(
            name = "Desk32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 24.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(12.75f)
                close()
                moveTo(26.75f, 4f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineTo(27f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(2f)
                verticalLineTo(7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                close()
                moveTo(7f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Desk32!!
    }

@Suppress("ObjectPropertyName")
private var _Desk32: ImageVector? = null
