package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSearch20: ImageVector
    get() {
        if (_PersonSearch20 != null) {
            return _PersonSearch20!!
        }
        _PersonSearch20 = ImageVector.Builder(
            name = "PersonSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(7.87f, 10.8f)
                arcToRelative(8.53f, 8.53f, 0f, false, true, -3.97f, 1.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.34f, -0.53f)
                lineToRelative(-0.44f, -0.44f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, 4.2f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, false, 16f, 13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(8.74f)
                curveToRelative(-0.12f, -0.36f, -0.3f, -0.7f, -0.5f, -1f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 1.7f, -0.83f, 2.97f, -2.13f, 3.8f)
                close()
                moveTo(4.5f, 17f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 15.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 17f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _PersonSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch20: ImageVector? = null
