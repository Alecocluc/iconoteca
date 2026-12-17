package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCard20: ImageVector
    get() {
        if (_ContactCard20 != null) {
            return _ContactCard20!!
        }
        _ContactCard20 = ImageVector.Builder(
            name = "ContactCard20",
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
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(-1.55f, 0.75f)
                horizontalLineToRelative(3.1f)
                curveToRelative(0.53f, 0f, 0.95f, 0.42f, 0.95f, 0.95f)
                curveToRelative(0f, 0.85f, -0.58f, 1.58f, -1.4f, 1.79f)
                lineToRelative(-0.06f, 0.01f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, -2.08f, 0f)
                lineToRelative(-0.06f, -0.01f)
                curveToRelative(-0.82f, -0.2f, -1.4f, -0.94f, -1.4f, -1.8f)
                curveToRelative(0f, -0.52f, 0.42f, -0.94f, 0.95f, -0.94f)
                close()
                moveTo(11f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _ContactCard20!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard20: ImageVector? = null
