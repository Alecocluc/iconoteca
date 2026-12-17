package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Compose16: ImageVector
    get() {
        if (_Compose16 != null) {
            return _Compose16!!
        }
        _Compose16 = ImageVector.Builder(
            name = "Compose16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.25f, 14f)
                horizontalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 11.25f)
                verticalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(4.47f, -0.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(7.59f, 9.47f)
                lineTo(6f, 10f)
                lineToRelative(0.53f, -1.6f)
                lineToRelative(6.19f, -6.18f)
                close()
            }
        }.build()
        return _Compose16!!
    }

@Suppress("ObjectPropertyName")
private var _Compose16: ImageVector? = null
