package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarCheckmark28: ImageVector
    get() {
        if (_StarCheckmark28 != null) {
            return _StarCheckmark28!!
        }
        _StarCheckmark28 = ImageVector.Builder(
            name = "StarCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.3f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-2.69f, 5.46f)
                lineToRelative(-6.02f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.48f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.02f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, 2.1f, 1.52f)
                lineToRelative(4.55f, -2.39f)
                arcTo(7.53f, 7.53f, 0f, false, true, 20.5f, 13f)
                curveToRelative(1.17f, 0f, 2.27f, 0.27f, 3.25f, 0.74f)
                lineToRelative(1.06f, -1.03f)
                curveToRelative(0.86f, -0.84f, 0.39f, -2.3f, -0.8f, -2.48f)
                lineToRelative(-6.02f, -0.87f)
                lineToRelative(-2.69f, -5.45f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-2.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _StarCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _StarCheckmark28: ImageVector? = null
