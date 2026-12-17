package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeMore20: ImageVector
    get() {
        if (_HomeMore20 != null) {
            return _HomeMore20!!
        }
        _HomeMore20 = ImageVector.Builder(
            name = "HomeMore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-7f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(2f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(9f, 2.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.95f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.69f, 0.5f, 1.11f)
                verticalLineToRelative(7.06f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.44f)
                curveToRelative(0f, -0.42f, 0.18f, -0.83f, 0.5f, -1.11f)
                lineTo(9f, 2.38f)
                close()
                moveToRelative(1.33f, 0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineToRelative(-5.5f, 4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.37f)
                verticalLineToRelative(7.06f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.37f)
                lineToRelative(-5.5f, -4.94f)
                close()
            }
        }.build()
        return _HomeMore20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMore20: ImageVector? = null
