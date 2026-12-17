package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desk32: ImageVector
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
                moveTo(26.75f, 4f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineTo(27f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(16f)
                verticalLineToRelative(12.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                close()
                moveTo(4f, 24.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(12f)
                horizontalLineTo(4f)
                verticalLineToRelative(12.75f)
                close()
                moveTo(11f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4f)
                close()
                moveTo(5.25f, 6f)
                curveTo(4.56f, 6f, 4f, 6.56f, 4f, 7.25f)
                verticalLineTo(10f)
                horizontalLineToRelative(24f)
                verticalLineTo(7.25f)
                curveTo(28f, 6.56f, 27.44f, 6f, 26.75f, 6f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Desk32!!
    }

@Suppress("ObjectPropertyName")
private var _Desk32: ImageVector? = null
