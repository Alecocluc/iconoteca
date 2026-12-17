package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WorkIq32: ImageVector
    get() {
        if (_WorkIq32 != null) {
            return _WorkIq32!!
        }
        _WorkIq32 = ImageVector.Builder(
            name = "WorkIq32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                arcToRelative(9f, 9f, 0f, false, true, -5f, 8.06f)
                verticalLineTo(18.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -5.5f, 5.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 3.5f, -3.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.49f, 0.1f, 0.95f, 0.28f, 1.37f)
                lineToRelative(0.02f, 0.05f)
                lineToRelative(0.04f, 0.08f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.16f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.48f, -5f)
                horizontalLineTo(19.5f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -5.1f, -2f)
                horizontalLineTo(8.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 2f, 17.75f)
                verticalLineTo(17f)
                arcTo(14f, 14f, 0f, false, true, 16f, 3f)
                close()
            }
        }.build()
        return _WorkIq32!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq32: ImageVector? = null
