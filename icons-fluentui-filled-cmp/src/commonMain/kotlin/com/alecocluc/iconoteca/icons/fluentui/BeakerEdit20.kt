package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerEdit20: ImageVector
    get() {
        if (_BeakerEdit20 != null) {
            return _BeakerEdit20!!
        }
        _BeakerEdit20 = ImageVector.Builder(
            name = "BeakerEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.68f)
                curveToRelative(0f, 0.58f, 0.15f, 1.15f, 0.42f, 1.66f)
                lineToRelative(0.41f, 0.77f)
                lineToRelative(-0.89f, 0.89f)
                horizontalLineTo(5.68f)
                lineToRelative(0.9f, -1.65f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.41f, -1.66f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(4.77f, 11.17f)
                lineTo(11.94f, 13f)
                horizontalLineToRelative(-6.8f)
                lineToRelative(-0.96f, 1.79f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(3.72f)
                lineToRelative(0.21f, -0.84f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.49f)
                close()
                moveToRelative(0.71f, 0.7f)
                lineToRelative(4.83f, -4.82f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _BeakerEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerEdit20: ImageVector? = null
