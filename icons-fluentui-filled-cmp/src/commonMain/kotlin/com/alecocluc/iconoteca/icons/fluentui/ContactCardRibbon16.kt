package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardRibbon16: ImageVector
    get() {
        if (_ContactCardRibbon16 != null) {
            return _ContactCardRibbon16!!
        }
        _ContactCardRibbon16 = ImageVector.Builder(
            name = "ContactCardRibbon16",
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
                verticalLineToRelative(1.79f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -2.37f, -0.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.13f, -0.02f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.85f)
                arcToRelative(4f, 4f, 0f, false, false, -1.28f, 2.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, 0.39f)
                arcToRelative(4.05f, 4.05f, 0f, false, false, 0.98f, 3.02f)
                verticalLineTo(13f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(4.26f, 2.96f)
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
                moveTo(16f, 10f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-1f, 3.46f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -4f, 0f)
                verticalLineToRelative(2.29f)
                curveToRelative(0f, 0.2f, 0.21f, 0.31f, 0.38f, 0.22f)
                lineTo(13f, 15f)
                lineToRelative(1.62f, 0.97f)
                curveToRelative(0.17f, 0.1f, 0.38f, -0.03f, 0.38f, -0.22f)
                verticalLineToRelative(-2.29f)
                close()
            }
        }.build()
        return _ContactCardRibbon16!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon16: ImageVector? = null
