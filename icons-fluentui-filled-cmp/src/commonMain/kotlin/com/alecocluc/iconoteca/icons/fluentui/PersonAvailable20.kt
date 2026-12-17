package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAvailable20: ImageVector
    get() {
        if (_PersonAvailable20 != null) {
            return _PersonAvailable20!!
        }
        _PersonAvailable20 = ImageVector.Builder(
            name = "PersonAvailable20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(-3f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.26f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.05f, 6.94f)
                curveToRelative(-0.4f, 0.04f, -0.8f, 0.06f, -1.21f, 0.06f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 2f, 13f)
                close()
                moveToRelative(17f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _PersonAvailable20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAvailable20: ImageVector? = null
