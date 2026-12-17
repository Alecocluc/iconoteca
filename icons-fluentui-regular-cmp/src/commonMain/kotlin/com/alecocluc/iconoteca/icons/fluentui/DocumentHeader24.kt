package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentHeader24: ImageVector
    get() {
        if (_DocumentHeader24 != null) {
            return _DocumentHeader24!!
        }
        _DocumentHeader24 = ImageVector.Builder(
            name = "DocumentHeader24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(20f, 4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 17.74f, 2f)
                horizontalLineTo(6.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 4.26f)
                verticalLineTo(19.9f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.26f, 22f)
                horizontalLineTo(17.9f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, -2.25f)
                verticalLineTo(4.1f)
                close()
                moveTo(6.24f, 3.5f)
                horizontalLineToRelative(11.6f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(15.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineTo(6.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                verticalLineTo(4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                close()
            }
        }.build()
        return _DocumentHeader24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeader24: ImageVector? = null
