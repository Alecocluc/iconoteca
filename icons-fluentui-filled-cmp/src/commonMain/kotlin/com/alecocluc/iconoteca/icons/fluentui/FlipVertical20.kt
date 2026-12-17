package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipVertical20: ImageVector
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
                moveTo(15.66f, 2.12f)
                curveToRelative(0.21f, 0.14f, 0.34f, 0.38f, 0.34f, 0.63f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.3f, -1.44f)
                lineToRelative(12.5f, -5.5f)
                curveToRelative(0.23f, -0.1f, 0.5f, -0.08f, 0.71f, 0.06f)
                close()
                moveTo(6.32f, 7.5f)
                horizontalLineToRelative(8.18f)
                verticalLineTo(3.9f)
                lineTo(6.32f, 7.5f)
                close()
                moveToRelative(9.68f, 10f)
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
