package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentRibbon28: ImageVector
    get() {
        if (_DocumentRibbon28 != null) {
            return _DocumentRibbon28!!
        }
        _DocumentRibbon28 = ImageVector.Builder(
            name = "DocumentRibbon28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(11.6f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -2.4f, 2.4f)
                horizontalLineTo(11f)
                verticalLineToRelative(-4.34f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7f, -8.06f)
                verticalLineTo(4.4f)
                arcTo(2.4f, 2.4f, 0f, false, true, 6.4f, 2f)
                horizontalLineTo(14f)
                close()
                moveTo(9f, 23.4f)
                curveToRelative(0.36f, -0.19f, 0.7f, -0.4f, 1f, -0.66f)
                verticalLineToRelative(3.56f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -1.13f, 0.55f)
                lineTo(6.5f, 25f)
                lineToRelative(-1.04f, 0.8f)
                lineToRelative(-1.33f, 1.05f)
                arcTo(0.7f, 0.7f, 0f, false, true, 3f, 26.3f)
                verticalLineToRelative(-3.56f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, 6f, 0.66f)
                close()
                moveTo(6.5f, 23f)
                arcTo(4.48f, 4.48f, 0f, false, true, 2f, 18.5f)
                arcTo(4.5f, 4.5f, 0f, true, true, 6.5f, 23f)
                close()
                moveToRelative(9f, -20.52f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(-0.09f, -0.13f, -0.2f, -0.25f, -0.3f, -0.37f)
                lineTo(15.75f, 2.7f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -0.26f, -0.22f)
                close()
            }
        }.build()
        return _DocumentRibbon28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon28: ImageVector? = null
