package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Class24: ImageVector
    get() {
        if (_Class24 != null) {
            return _Class24!!
        }
        _Class24 = ImageVector.Builder(
            name = "Class24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 4.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 19.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 2f)
                horizontalLineToRelative(0.3f)
                verticalLineToRelative(8.17f)
                curveToRelative(0f, 0.75f, 0.78f, 1.01f, 1.31f, 0.74f)
                lineToRelative(0.09f, -0.06f)
                lineToRelative(2.1f, -1.2f)
                lineToRelative(2.13f, 1.23f)
                curveToRelative(0.45f, 0.31f, 1.26f, 0.1f, 1.35f, -0.59f)
                lineToRelative(0.01f, -0.12f)
                verticalLineTo(2f)
                horizontalLineToRelative(3.21f)
                close()
                moveToRelative(-4.7f, 0f)
                verticalLineToRelative(7.08f)
                lineToRelative(-1.63f, -0.94f)
                arcToRelative(0.93f, 0.93f, 0f, false, false, -0.8f, 0.03f)
                lineToRelative(-0.1f, 0.06f)
                lineToRelative(-1.48f, 0.85f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _Class24!!
    }

@Suppress("ObjectPropertyName")
private var _Class24: ImageVector? = null
