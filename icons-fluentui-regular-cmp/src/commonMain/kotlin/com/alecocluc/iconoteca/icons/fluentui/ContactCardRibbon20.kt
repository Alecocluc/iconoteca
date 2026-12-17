package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardRibbon20: ImageVector
    get() {
        if (_ContactCardRibbon20 != null) {
            return _ContactCardRibbon20!!
        }
        _ContactCardRibbon20 = ImageVector.Builder(
            name = "ContactCardRibbon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-4f, 3.2f)
                curveToRelative(0f, -0.53f, 0.42f, -0.95f, 0.95f, -0.95f)
                horizontalLineToRelative(3.1f)
                curveToRelative(0.53f, 0f, 0.95f, 0.42f, 0.95f, 0.95f)
                curveToRelative(0f, 0.85f, -0.58f, 1.58f, -1.4f, 1.79f)
                lineToRelative(-0.06f, 0.01f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, -2.08f, 0f)
                lineToRelative(-0.06f, -0.01f)
                curveToRelative(-0.82f, -0.2f, -1.4f, -0.94f, -1.4f, -1.8f)
                close()
                moveTo(11.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.63f)
                curveToRelative(0.09f, -0.35f, 0.23f, -0.7f, 0.4f, -1f)
                horizontalLineTo(11.5f)
                close()
                moveToRelative(-7.75f, 4f)
                horizontalLineToRelative(8.79f)
                curveToRelative(0.13f, 0.23f, 0.28f, 0.45f, 0.46f, 0.65f)
                verticalLineTo(16f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 16f, 2f, 15.22f, 2f, 14.25f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 4.78f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.79f)
                curveToRelative(-0.3f, -0.18f, -0.65f, -0.32f, -1f, -0.41f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
                moveTo(19f, 13f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-1f, 3.46f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -4f, 0f)
                verticalLineToRelative(2.29f)
                curveToRelative(0f, 0.2f, 0.21f, 0.31f, 0.38f, 0.22f)
                lineTo(16f, 18f)
                lineToRelative(1.62f, 0.97f)
                curveToRelative(0.17f, 0.1f, 0.38f, -0.03f, 0.38f, -0.22f)
                verticalLineToRelative(-2.29f)
                close()
            }
        }.build()
        return _ContactCardRibbon20!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardRibbon20: ImageVector? = null
