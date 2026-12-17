package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Organization24: ImageVector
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
                moveTo(11.75f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 9.43f)
                verticalLineToRelative(2.07f)
                horizontalLineTo(7.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(0.83f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-0.83f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.83f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-0.83f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(12.5f)
                verticalLineTo(9.43f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11.75f, 2f)
                close()
                moveTo(9.5f, 5.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(4f, 18.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(17.25f, 16f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
            }
        }.build()
        return _Organization24!!
    }

@Suppress("ObjectPropertyName")
private var _Organization24: ImageVector? = null
