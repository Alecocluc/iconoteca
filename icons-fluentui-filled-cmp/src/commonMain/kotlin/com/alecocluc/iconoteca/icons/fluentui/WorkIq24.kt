package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WorkIq24: ImageVector
    get() {
        if (_WorkIq24 != null) {
            return _WorkIq24!!
        }
        _WorkIq24 = ImageVector.Builder(
            name = "WorkIq24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -3.5f, 5.76f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, true, false, -4f, 4f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.25f)
                arcTo(2.5f, 2.5f, 0f, true, true, 17f, 14f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(4f, 4f, 0f, false, true, -3.97f, -3.5f)
                horizontalLineTo(14.5f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -3.77f, -1.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 13.5f)
                verticalLineTo(13f)
                arcTo(10f, 10f, 0f, false, true, 12f, 3f)
                close()
            }
        }.build()
        return _WorkIq24!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq24: ImageVector? = null
