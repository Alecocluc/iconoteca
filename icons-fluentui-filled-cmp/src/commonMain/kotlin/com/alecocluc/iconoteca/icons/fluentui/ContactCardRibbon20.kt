package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardRibbon20: ImageVector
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
                moveTo(3.5f, 4f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-0.35f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.87f, -3.65f)
                horizontalLineToRelative(-0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.04f)
                arcTo(4f, 4f, 0f, false, true, 18f, 9.54f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(1.55f, 0.75f)
                curveToRelative(0.53f, 0f, 0.95f, 0.42f, 0.95f, 0.95f)
                curveToRelative(0f, 0.85f, -0.58f, 1.58f, -1.4f, 1.79f)
                lineToRelative(-0.06f, 0.01f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, -2.08f, 0f)
                lineToRelative(-0.06f, -0.01f)
                curveToRelative(-0.82f, -0.2f, -1.4f, -0.94f, -1.4f, -1.8f)
                curveToRelative(0f, -0.52f, 0.42f, -0.94f, 0.95f, -0.94f)
                horizontalLineToRelative(3.1f)
                close()
                moveTo(11f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(8f, 4.5f)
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
