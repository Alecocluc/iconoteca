package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCard16: ImageVector
    get() {
        if (_ContactCard16 != null) {
            return _ContactCard16!!
        }
        _ContactCard16 = ImageVector.Builder(
            name = "ContactCard16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.75f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(2.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(2.75f)
                close()
                moveTo(9.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(5.26f, 7.71f)
                arcToRelative(1.36f, 1.36f, 0f, true, false, 0f, -2.71f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, 0f, 2.71f)
                close()
                moveToRelative(-1.4f, 0.68f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, -0.86f, 0.86f)
                curveToRelative(0f, 0.77f, 0.52f, 1.43f, 1.27f, 1.62f)
                lineToRelative(0.05f, 0.01f)
                curveToRelative(0.62f, 0.16f, 1.27f, 0.16f, 1.88f, 0f)
                horizontalLineToRelative(0.06f)
                arcToRelative(1.67f, 1.67f, 0f, false, false, 1.26f, -1.63f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, -0.86f, -0.86f)
                horizontalLineToRelative(-2.8f)
                close()
            }
        }.build()
        return _ContactCard16!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard16: ImageVector? = null
