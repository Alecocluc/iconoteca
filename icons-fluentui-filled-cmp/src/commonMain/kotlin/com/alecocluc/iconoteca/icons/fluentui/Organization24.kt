package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Organization24: ImageVector
    get() {
        if (_Organization24 != null) {
            return _Organization24!!
        }
        _Organization24 = ImageVector.Builder(
            name = "Organization24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.75f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 4.5f, 3.68f)
                verticalLineToRelative(2.07f)
                horizontalLineToRelative(3.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.82f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-0.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.82f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-0.82f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(11f)
                verticalLineTo(9.43f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3f, -3.68f)
                close()
            }
        }.build()
        return _Organization24!!
    }

@Suppress("ObjectPropertyName")
private var _Organization24: ImageVector? = null
