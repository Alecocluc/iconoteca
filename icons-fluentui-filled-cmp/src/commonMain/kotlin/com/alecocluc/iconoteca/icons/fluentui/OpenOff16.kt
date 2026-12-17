package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OpenOff16: ImageVector
    get() {
        if (_OpenOff16 != null) {
            return _OpenOff16!!
        }
        _OpenOff16 = ImageVector.Builder(
            name = "OpenOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.8f, 13.52f)
                curveToRelative(-0.43f, 0.3f, -0.97f, 0.48f, -1.55f, 0.48f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 11.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.58f, 0.18f, -1.12f, 0.48f, -1.56f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.34f, -1.33f)
                close()
                moveToRelative(-1.1f, -1.1f)
                lineTo(3.6f, 4.28f)
                curveToRelative(-0.06f, 0.14f, -0.09f, 0.3f, -0.09f, 0.46f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.16f, 0f, 0.32f, -0.03f, 0.46f, -0.09f)
                close()
                moveTo(8.54f, 6.4f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(2.91f, -2.9f)
                verticalLineToRelative(2.68f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.69f)
                lineTo(8.53f, 6.4f)
                close()
                moveToRelative(5.41f, 5.41f)
                lineToRelative(-1.44f, -1.44f)
                verticalLineToRelative(-0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.2f, -0.02f, 0.39f, -0.06f, 0.57f)
                close()
                moveTo(4.18f, 2.06f)
                lineTo(5.62f, 3.5f)
                horizontalLineToRelative(0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.2f, 0f, -0.39f, 0.02f, -0.57f, 0.06f)
                close()
            }
        }.build()
        return _OpenOff16!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff16: ImageVector? = null
