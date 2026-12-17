package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafOne24: ImageVector
    get() {
        if (_LeafOne24 != null) {
            return _LeafOne24!!
        }
        _LeafOne24 = ImageVector.Builder(
            name = "LeafOne24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.04f, 3.05f)
                curveToRelative(0.68f, -0.45f, 1.6f, -0.38f, 2.2f, 0.22f)
                lineToRelative(3.7f, 3.71f)
                arcToRelative(7f, 7f, 0f, false, true, -4.19f, 11.91f)
                verticalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-2.36f)
                arcTo(7f, 7f, 0f, false, true, 7.05f, 7f)
                lineToRelative(3.71f, -3.72f)
                curveToRelative(0.09f, -0.08f, 0.18f, -0.16f, 0.28f, -0.22f)
                close()
                moveTo(12f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.63f)
                curveToRelative(0.5f, 0.07f, 1f, 0.07f, 1.5f, 0f)
                verticalLineToRelative(-5.63f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12f, 11f)
                close()
            }
        }.build()
        return _LeafOne24!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne24: ImageVector? = null
