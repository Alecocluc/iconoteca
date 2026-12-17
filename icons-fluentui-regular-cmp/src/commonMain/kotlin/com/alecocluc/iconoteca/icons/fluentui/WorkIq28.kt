package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WorkIq28: ImageVector
    get() {
        if (_WorkIq28 != null) {
            return _WorkIq28!!
        }
        _WorkIq28 = ImageVector.Builder(
            name = "WorkIq28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -4.5f, 6.87f)
                verticalLineToRelative(0.63f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-0.15f)
                curveToRelative(-0.48f, 0.1f, -0.99f, 0.15f, -1.5f, 0.15f)
                horizontalLineTo(17f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 4.5f, -4.5f)
                verticalLineToRelative(2.2f)
                arcToRelative(6f, 6f, 0f, false, false, 3f, -5.2f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, -21f, 0f)
                verticalLineToRelative(0.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.25f)
                arcTo(5.25f, 5.25f, 0f, false, true, 2f, 15.75f)
                verticalLineTo(15f)
                arcTo(12f, 12f, 0f, false, true, 14f, 3f)
                close()
                moveToRelative(3f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(6f, 6f, 0f, false, false, 1.5f, -0.19f)
                verticalLineTo(18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _WorkIq28!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq28: ImageVector? = null
