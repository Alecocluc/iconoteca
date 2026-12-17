package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAvailable16: ImageVector
    get() {
        if (_PersonAvailable16 != null) {
            return _PersonAvailable16!!
        }
        _PersonAvailable16 = ImageVector.Builder(
            name = "PersonAvailable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.89f, 5.24f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -2.62f, 1.75f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2.62f, -1.75f)
                close()
                moveTo(3.5f, 8f)
                horizontalLineToRelative(2.1f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.62f, 5.95f)
                curveTo(3.55f, 13.64f, 2f, 11.73f, 2f, 10f)
                verticalLineToRelative(-0.25f)
                curveTo(2f, 8.95f, 2.67f, 8f, 3.5f, 8f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9.5f, 11.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _PersonAvailable16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAvailable16: ImageVector? = null
