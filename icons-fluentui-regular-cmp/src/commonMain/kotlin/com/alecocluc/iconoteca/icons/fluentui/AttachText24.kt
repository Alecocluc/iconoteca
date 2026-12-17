package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AttachText24: ImageVector
    get() {
        if (_AttachText24 != null) {
            return _AttachText24!!
        }
        _AttachText24 = ImageVector.Builder(
            name = "AttachText24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 3.5f)
                curveToRelative(2.28f, 0f, 4.14f, 1.8f, 4.25f, 4.04f)
                verticalLineTo(18.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0.16f)
                verticalLineTo(9f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 8.9f)
                verticalLineToRelative(9.6f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0.12f)
                verticalLineTo(7.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -5.5f, -0.17f)
                verticalLineTo(17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(7.75f)
                curveTo(3f, 5.4f, 4.9f, 3.5f, 7.25f, 3.5f)
                close()
                moveToRelative(9f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(2.6f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-6.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(6.6f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-6.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(6.6f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-6.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(6.6f)
                close()
            }
        }.build()
        return _AttachText24!!
    }

@Suppress("ObjectPropertyName")
private var _AttachText24: ImageVector? = null
