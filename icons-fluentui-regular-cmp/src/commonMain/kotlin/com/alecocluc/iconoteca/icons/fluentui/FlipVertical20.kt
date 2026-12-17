package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipVertical20: ImageVector
    get() {
        if (_FlipVertical20 != null) {
            return _FlipVertical20!!
        }
        _FlipVertical20 = ImageVector.Builder(
            name = "FlipVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.77f, 2.08f)
                curveToRelative(0.14f, 0.1f, 0.23f, 0.25f, 0.23f, 0.42f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, -0.95f)
                lineToRelative(13f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, 0.03f)
                close()
                moveTo(4.77f, 8f)
                horizontalLineTo(15f)
                verticalLineTo(3.28f)
                lineTo(4.78f, 8f)
                close()
                moveTo(16f, 17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.45f)
                lineToRelative(-13f, -6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2.5f, 11f)
                horizontalLineToRelative(13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _FlipVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical20: ImageVector? = null
