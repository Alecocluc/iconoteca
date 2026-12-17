package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WorkIq28: ImageVector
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
                verticalLineTo(16.5f)
                arcTo(4.5f, 4.5f, 0f, true, false, 17f, 21f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, true, true, 3f, -3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(23f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                horizontalLineTo(17f)
                curveToRelative(-1.52f, 0f, -2.9f, -0.57f, -3.97f, -1.5f)
                horizontalLineTo(7.25f)
                arcTo(5.25f, 5.25f, 0f, false, true, 2f, 15.75f)
                verticalLineTo(15f)
                arcTo(12f, 12f, 0f, false, true, 14f, 3f)
                close()
            }
        }.build()
        return _WorkIq28!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq28: ImageVector? = null
