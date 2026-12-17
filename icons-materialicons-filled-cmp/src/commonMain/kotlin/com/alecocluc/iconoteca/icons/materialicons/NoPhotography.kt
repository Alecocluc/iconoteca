package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoPhotography: ImageVector
    get() {
        if (_NoPhotography != null) {
            return _NoPhotography!!
        }
        _NoPhotography = ImageVector.Builder(
            name = "NoPhotography",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.94f, 8.12f)
                lineTo(7.48f, 4.66f)
                lineTo(9f, 3f)
                horizontalLineToRelative(6f)
                lineToRelative(1.83f, 2f)
                horizontalLineTo(20f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.05f, -0.01f, 0.1f, -0.02f, 0.16f)
                lineToRelative(-5.1f, -5.1f)
                curveToRelative(0.08f, -0.35f, 0.12f, -0.7f, 0.12f, -1.06f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                curveToRelative(-0.36f, 0f, -0.71f, 0.04f, -1.06f, 0.12f)
                close()
                moveToRelative(9.55f, 15.19f)
                lineTo(18.17f, 21f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.59f, 0.27f, -1.12f, 0.68f, -1.49f)
                lineToRelative(-2f, -2f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveToRelative(-6f, -5.99f)
                lineToRelative(-1.5f, -1.5f)
                curveToRelative(-0.32f, 0.1f, -0.64f, 0.18f, -0.99f, 0.18f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                curveToRelative(0f, -0.35f, 0.08f, -0.67f, 0.19f, -0.98f)
                lineToRelative(-1.5f, -1.5f)
                arcTo(4.74f, 4.74f, 0f, false, false, 7f, 13f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                curveToRelative(0.91f, 0f, 1.76f, -0.25f, 2.49f, -0.68f)
                close()
            }
        }.build()
        return _NoPhotography!!
    }

@Suppress("ObjectPropertyName")
private var _NoPhotography: ImageVector? = null
