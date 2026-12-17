package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCard24: ImageVector
    get() {
        if (_ContactCard24 != null) {
            return _ContactCard24!!
        }
        _ContactCard24 = ImageVector.Builder(
            name = "ContactCard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(22f, 19f, 21f, 20f, 19.75f, 20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(-10f, 8.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(0.6f)
                curveToRelative(0.17f, 1.11f, 1.1f, 1.65f, 2.5f, 1.65f)
                curveToRelative(1.33f, 0f, 2.24f, -0.49f, 2.46f, -1.5f)
                lineToRelative(0.03f, -0.15f)
                lineToRelative(0.01f, -0.1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.65f, -0.74f)
                lineToRelative(-0.1f, -0.01f)
                close()
                moveToRelative(8f, 0.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineTo(17.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.49f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(8f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(9.75f, 1f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(17.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _ContactCard24!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard24: ImageVector? = null
