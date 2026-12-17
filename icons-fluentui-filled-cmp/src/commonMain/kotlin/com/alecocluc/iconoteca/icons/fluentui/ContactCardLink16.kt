package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardLink16: ImageVector
    get() {
        if (_ContactCardLink16 != null) {
            return _ContactCardLink16!!
        }
        _ContactCardLink16 = ImageVector.Builder(
            name = "ContactCardLink16",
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
                verticalLineToRelative(4.59f)
                arcTo(3.49f, 3.49f, 0f, false, false, 13.5f, 9f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.75f, 0f, -1.45f, 0.24f, -2.02f, 0.64f)
                curveToRelative(0.03f, -0.12f, 0.04f, -0.25f, 0.04f, -0.39f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, -0.86f, -0.86f)
                horizontalLineToRelative(-2.8f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, -0.86f, 0.86f)
                curveToRelative(0f, 0.77f, 0.52f, 1.43f, 1.27f, 1.62f)
                lineToRelative(0.05f, 0.01f)
                curveToRelative(0.62f, 0.16f, 1.27f, 0.16f, 1.88f, 0f)
                horizontalLineToRelative(0.06f)
                lineToRelative(0.17f, -0.06f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -0.4f, 2.18f)
                horizontalLineTo(2.76f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(4.26f, 2.96f)
                arcToRelative(1.36f, 1.36f, 0f, true, false, 0f, -2.71f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, 0f, 2.71f)
                close()
                moveTo(9.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ContactCardLink16!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardLink16: ImageVector? = null
